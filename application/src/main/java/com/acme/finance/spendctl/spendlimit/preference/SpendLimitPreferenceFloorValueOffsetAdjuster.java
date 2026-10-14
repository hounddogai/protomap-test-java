package com.acme.finance.spendctl.spendlimit.preference;

public record SpendLimitPreferenceFloorValueOffsetAdjuster(double weight) implements SpendLimitPreferenceStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(SpendLimitPreference item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
