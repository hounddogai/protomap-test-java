package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureOverrideAdjuster(double step) implements ExposureOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
