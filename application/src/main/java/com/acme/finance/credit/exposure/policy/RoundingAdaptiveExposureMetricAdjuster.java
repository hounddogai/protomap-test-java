package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveExposureMetricAdjuster(double step) implements AdaptiveExposureMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveExposureMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
