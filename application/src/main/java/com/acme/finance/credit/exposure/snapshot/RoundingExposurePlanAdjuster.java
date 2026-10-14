package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposurePlanAdjuster(double step) implements ExposurePlanStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposurePlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
