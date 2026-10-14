package com.acme.finance.investor.capitalcall.variance;

public record PercentAdaptiveCapitalCallVarianceAdjuster(double percent) implements AdaptiveCapitalCallVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveCapitalCallVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
