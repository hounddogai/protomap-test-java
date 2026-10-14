package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyExposureVarianceAdjuster(double step) implements LegacyExposureVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyExposureVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
