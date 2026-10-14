package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictRemeasurementPlanAdjuster(double step) implements StrictRemeasurementPlanFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictRemeasurementPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
