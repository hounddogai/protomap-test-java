package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureTargetAdjuster(double step) implements ExposureTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
