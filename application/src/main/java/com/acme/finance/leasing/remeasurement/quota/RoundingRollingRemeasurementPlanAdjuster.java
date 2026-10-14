package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingRemeasurementPlanAdjuster(double step) implements RollingRemeasurementPlanModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingRemeasurementPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
