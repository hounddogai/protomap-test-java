package com.acme.finance.taxops.withholding.schedule;

public record PercentWeightedWithholdingBundleAdjuster(double percent) implements WeightedWithholdingBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedWithholdingBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
