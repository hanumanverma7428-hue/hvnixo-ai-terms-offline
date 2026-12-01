package com.hvnixo.offlineaiterms;

import java.util.ArrayList;
import java.util.List;

/** Original plain-English definitions. No network, no third-party content. */
public final class Terms {
    private Terms() {}

    public static List<Term> all() {
        List<Term> t = new ArrayList<>();
        t.add(new Term("AI agent", "Agents", "Software that can plan steps and use tools to finish a task, instead of only answering a question."));
        t.add(new Term("Agent harness", "Agents", "The program around a model that gives it tools, memory and rules for when to stop."));
        t.add(new Term("Tool use", "Agents", "When a model calls an outside program, such as a calculator, browser or code runner, to get something done."));
        t.add(new Term("Benchmark", "Evaluation", "A fixed set of tasks used to compare systems. A score only means as much as the tasks it contains."));
        t.add(new Term("Hallucination", "Safety", "When a model states something confidently that is not true."));
        t.add(new Term("Grounding", "Safety", "Connecting an answer to real sources so it can be checked."));
        t.add(new Term("Retrieval", "Models", "Finding relevant documents first, then giving them to a model to use in its answer."));
        t.add(new Term("RAG", "Models", "Retrieval-augmented generation: look up facts, then write an answer using those facts."));
        t.add(new Term("Token", "Models", "A small piece of text. Models read and write tokens, not whole words."));
        t.add(new Term("Context window", "Models", "The amount of text a model can consider at one time."));
        t.add(new Term("Fine-tuning", "Models", "Extra training on a smaller, specific dataset to change how a model behaves."));
        t.add(new Term("Inference", "Models", "Running a trained model to produce an answer."));
        t.add(new Term("Parameter", "Models", "A number inside a model that is learned during training."));
        t.add(new Term("Multimodal", "Models", "A model that can work with more than one kind of input, such as text and images."));
        t.add(new Term("Prompt", "Using AI", "The instructions and information you give a model."));
        t.add(new Term("System prompt", "Using AI", "Hidden instructions that set the rules for how a model should behave."));
        t.add(new Term("Chain of thought", "Using AI", "A series of intermediate steps a model writes before its final answer."));
        t.add(new Term("Guardrail", "Safety", "A rule that stops a system from doing something outside its allowed behavior."));
        t.add(new Term("Human in the loop", "Safety", "A design where a person must approve an important action before it happens."));
        t.add(new Term("Observe mode", "Safety", "A test setting where a system reports what it would do without actually doing it."));
        t.add(new Term("Branch protection", "Code", "A repository rule that controls who or what can merge code."));
        t.add(new Term("Pull request", "Code", "A proposed change to a codebase that others can review before it is merged."));
        t.add(new Term("Code review", "Code", "Checking a proposed change for bugs, security problems and style."));
        t.add(new Term("Merge conflict", "Code", "When two changes touch the same lines and the tool cannot combine them automatically."));
        t.add(new Term("CI check", "Code", "An automated test that runs when code is pushed."));
        t.add(new Term("Regression", "Code", "A change that breaks something that used to work."));
        t.add(new Term("Dependency", "Code", "Outside code that a project needs to run."));
        t.add(new Term("Open source", "Code", "Code whose license lets people use, study and change it."));
        t.add(new Term("License", "Code", "The legal terms that say how software may be used."));
        t.add(new Term("API", "Using AI", "A defined way for one program to talk to another."));
        t.add(new Term("Rate limit", "Using AI", "A cap on how many requests a service will accept in a period of time."));
        t.add(new Term("Latency", "Using AI", "The delay between sending a request and getting a response."));
        t.add(new Term("Fine-grained control", "Using AI", "Being able to set exact rules for a small part of a system."));
        t.add(new Term("Synthetic content", "Media", "Media made or changed by AI rather than recorded from real life."));
        t.add(new Term("Voiceover", "Media", "Spoken narration laid over a video."));
        t.add(new Term("Caption", "Media", "On-screen text of what is being said."));
        t.add(new Term("Render", "Media", "Computing the final video file from all the edits."));
        t.add(new Term("Frame rate", "Media", "How many still images per second make up a video."));
        t.add(new Term("Resolution", "Media", "The number of pixels in each video frame, such as 1920 by 1080."));
        t.add(new Term("Transparency", "Safety", "Publishing enough detail about how a system was tested that readers can judge it."));
        t.add(new Term("Disclaimer", "Safety", "A short statement of a limit or condition attached to a claim."));
        return t;
    }
}
