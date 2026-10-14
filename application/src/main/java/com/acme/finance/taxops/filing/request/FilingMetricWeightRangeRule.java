package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public record FilingMetricWeightRangeRule(double min, double max) implements FilingMetricRule {
    @Override
    public List<String> check(FilingMetric item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
