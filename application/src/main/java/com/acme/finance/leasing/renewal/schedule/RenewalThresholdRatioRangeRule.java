package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record RenewalThresholdRatioRangeRule(double min, double max) implements RenewalThresholdRule {
    @Override
    public List<String> check(RenewalThreshold item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
