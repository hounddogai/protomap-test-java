package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public record LeaseMetricThresholdRangeRule(double min, double max) implements LeaseMetricRule {
    @Override
    public List<String> check(LeaseMetric item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
