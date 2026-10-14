package com.acme.finance.regreport.filing.tier;

public record PercentStrictFilingVarianceAdjuster(double percent) implements StrictFilingVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictFilingVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
