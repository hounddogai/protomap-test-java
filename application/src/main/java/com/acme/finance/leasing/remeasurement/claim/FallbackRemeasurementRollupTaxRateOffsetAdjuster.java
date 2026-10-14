package com.acme.finance.leasing.remeasurement.claim;

public record FallbackRemeasurementRollupTaxRateOffsetAdjuster(
        double weight) implements FallbackRemeasurementRollupFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(FallbackRemeasurementRollup item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
