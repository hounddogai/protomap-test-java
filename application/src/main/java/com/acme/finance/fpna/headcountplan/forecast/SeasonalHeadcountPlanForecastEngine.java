package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the seasonal headcount plan forecast steps in order and keeps a trace of each. */
public final class SeasonalHeadcountPlanForecastEngine {
    private final List<SeasonalHeadcountPlanForecastAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public SeasonalHeadcountPlanForecastEngine(
            List<SeasonalHeadcountPlanForecastAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<SeasonalHeadcountPlanForecastAdjuster> getSteps() {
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

    public double compute(SeasonalHeadcountPlanForecast item) {
        double current = item.measuredValue();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            SeasonalHeadcountPlanForecastAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<SeasonalHeadcountPlanForecast> items) {
        Map<String, Double> results = new HashMap<>();
        for (SeasonalHeadcountPlanForecast item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
