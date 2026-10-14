package com.acme.finance.leasing.remeasurement.rule;

public record CapRemeasurementRuleAdjuster(double cap) implements RemeasurementRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementRule item, double value) {
        return Math.min(value, cap);
    }
}
