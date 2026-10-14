package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the template exception steps in order and keeps a trace of each. */
public final class TemplateExceptionEngine {
    private final List<TemplateExceptionModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public TemplateExceptionEngine(
            List<TemplateExceptionModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<TemplateExceptionModifier> getSteps() {
        return steps;
    }

    public List<String> getTrace() {
        return trace;
    }

    public void setTrace(List<String> trace) {
        this.trace = trace;
    }

    public double getFloor() {
        return floor;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double evaluate(TemplateException item) {
        double current = item.weightedExposure();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            TemplateExceptionModifier step = steps.get(index);
            double before = current;
            current = step.adjust(item, current);
            if (before != current) {
                trace.add(String.format("%s. %s changed %s to %s", index + 1, step.describe(), before, current));
            }
        }
        if (current < floor) {
            return floor;
        }
        if (current > ceiling) {
            return ceiling;
        }
        return current;
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<TemplateException> items) {
        Map<String, Double> results = new HashMap<>();
        for (TemplateException item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
