package com.acme.finance.leasing.rightofuse.preference;

public record LegacyRightOfUsePreferenceFloorValueOffsetAdjuster(
        double weight) implements LegacyRightOfUsePreferenceStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(LegacyRightOfUsePreference item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
