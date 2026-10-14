package com.acme.finance.leasing.remeasurement.mapping;

public record LenientRemeasurementRollupRatioOffsetAdjuster(
        double weight) implements LenientRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(LenientRemeasurementRollup item, double value) {
        return value + item.getRatio() * weight;
    }
}
