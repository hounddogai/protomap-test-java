package com.acme.finance.cashmgmt.pool.metric;

public record LenientPoolThresholdTaxRateOffsetAdjuster(double weight) implements LenientPoolThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(LenientPoolThreshold item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
