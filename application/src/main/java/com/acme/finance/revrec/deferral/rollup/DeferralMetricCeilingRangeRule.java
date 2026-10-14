package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record DeferralMetricCeilingRangeRule(double min, double max) implements DeferralMetricRule {
    @Override
    public List<String> check(DeferralMetric item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
