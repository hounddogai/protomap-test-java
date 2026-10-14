package com.acme.finance.taxops.filing.segment;

public record LegacyFilingThresholdFloorValueOffsetAdjuster(double weight) implements LegacyFilingThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(LegacyFilingThreshold item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
