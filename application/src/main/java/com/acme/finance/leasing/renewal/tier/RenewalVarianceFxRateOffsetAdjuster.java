package com.acme.finance.leasing.renewal.tier;

public record RenewalVarianceFxRateOffsetAdjuster(double weight) implements RenewalVarianceFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RenewalVariance item, double value) {
        return value + item.getFxRate() * weight;
    }
}
