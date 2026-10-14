package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScenarioEstimateCeilingRangeRule(double min, double max) implements ScenarioEstimateRule {
    @Override
    public List<String> check(ScenarioEstimate item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
