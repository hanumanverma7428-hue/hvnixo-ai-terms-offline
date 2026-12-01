package com.hvnixo.offlineaiterms;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {
    private List<Term> data;
    private List<Term> shown;
    private ArrayAdapter<String> adapter;
    private SharedPreferences prefs;
    private EditText search;
    private Spinner category;
    private boolean savedOnly = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        prefs = getSharedPreferences("offline_ai_terms", Context.MODE_PRIVATE);
        data = Terms.all();
        shown = new ArrayList<>(data);

        search = findViewById(R.id.search);
        category = findViewById(R.id.category);
        ListView list = findViewById(R.id.list);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names(shown));
        list.setAdapter(adapter);

        List<String> cats = new ArrayList<>();
        cats.add("All");
        for (Term t : data) if (!cats.contains(t.category)) cats.add(t.category);
        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, cats);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        category.setAdapter(catAdapter);

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int c, int d) {}
            public void onTextChanged(CharSequence s, int a, int c, int d) { filter(); }
            public void afterTextChanged(Editable s) {}
        });
        category.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> p, View v, int i, long id) { filter(); }
            public void onNothingSelected(AdapterView<?> p) {}
        });
        list.setOnItemClickListener((p, v, i, id) -> show(shown.get(i)));

        Button daily = findViewById(R.id.daily);
        daily.setOnClickListener(v -> {
            int day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR);
            show(data.get(day % data.size()));
        });
        Button saved = findViewById(R.id.saved);
        saved.setOnClickListener(v -> {
            savedOnly = !savedOnly;
            saved.setText(savedOnly ? "Saved: on" : "Saved");
            filter();
        });
    }

    private List<String> names(List<Term> terms) {
        List<String> out = new ArrayList<>();
        for (Term t : terms) out.add(t.name + "  ·  " + t.category);
        return out;
    }

    private void filter() {
        String q = search.getText().toString().toLowerCase(Locale.US).trim();
        String cat = String.valueOf(category.getSelectedItem());
        shown = new ArrayList<>();
        for (Term t : data) {
            boolean okCat = "All".equals(cat) || cat.equals(t.category);
            boolean okQ = q.isEmpty() || t.name.toLowerCase(Locale.US).contains(q)
                    || t.definition.toLowerCase(Locale.US).contains(q);
            boolean okSaved = !savedOnly || prefs.getBoolean(t.name, false);
            if (okCat && okQ && okSaved) shown.add(t);
        }
        adapter.clear();
        adapter.addAll(names(shown));
        adapter.notifyDataSetChanged();
    }

    private void show(Term t) {
        boolean isSaved = prefs.getBoolean(t.name, false);
        String body = t.definition + "\n\nCategory: " + t.category;
        new AlertDialog.Builder(this)
                .setTitle(t.name)
                .setMessage(body)
                .setPositiveButton(isSaved ? "Remove bookmark" : "Bookmark", (d, w) -> {
                    prefs.edit().putBoolean(t.name, !isSaved).apply();
                    Toast.makeText(this, isSaved ? "Removed" : "Saved", Toast.LENGTH_SHORT).show();
                    filter();
                })
                .setNegativeButton("Close", null)
                .show();
    }
}
