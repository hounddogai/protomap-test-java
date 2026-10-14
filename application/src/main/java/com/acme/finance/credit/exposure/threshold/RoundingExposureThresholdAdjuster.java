package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureThresholdAdjuster(double step) implements ExposureThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
