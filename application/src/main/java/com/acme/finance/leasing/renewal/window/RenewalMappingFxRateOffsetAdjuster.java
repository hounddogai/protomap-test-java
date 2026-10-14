package com.acme.finance.leasing.renewal.window;

public record RenewalMappingFxRateOffsetAdjuster(double weight) implements RenewalMappingModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RenewalMapping item, double value) {
        return value + item.getFxRate() * weight;
    }
}
