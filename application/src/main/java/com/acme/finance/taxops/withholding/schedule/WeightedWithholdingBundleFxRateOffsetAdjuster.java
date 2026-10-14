package com.acme.finance.taxops.withholding.schedule;

public record WeightedWithholdingBundleFxRateOffsetAdjuster(
        double weight) implements WeightedWithholdingBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(WeightedWithholdingBundle item, double value) {
        return value + item.getFxRate() * weight;
    }
}
