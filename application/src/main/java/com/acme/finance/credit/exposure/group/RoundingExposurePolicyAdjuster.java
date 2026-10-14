package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposurePolicyAdjuster(double step) implements ExposurePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposurePolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
