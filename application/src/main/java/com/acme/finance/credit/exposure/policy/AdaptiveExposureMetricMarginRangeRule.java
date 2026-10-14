package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureMetricMarginRangeRule(double min, double max) implements AdaptiveExposureMetricRule {
    @Override
    public List<String> check(AdaptiveExposureMetric item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
