package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;

public record BillingCycleThresholdRangeRule(double min, double max) implements BillingCycleRule {
    @Override
    public List<String> check(BillingCycle item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
