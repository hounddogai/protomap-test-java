package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualRemeasurementPolicyAdjuster(double step) implements ManualRemeasurementPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualRemeasurementPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
