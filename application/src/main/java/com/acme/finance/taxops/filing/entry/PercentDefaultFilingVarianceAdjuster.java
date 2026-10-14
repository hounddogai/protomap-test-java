package com.acme.finance.taxops.filing.entry;

public record PercentDefaultFilingVarianceAdjuster(double percent) implements DefaultFilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultFilingVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
