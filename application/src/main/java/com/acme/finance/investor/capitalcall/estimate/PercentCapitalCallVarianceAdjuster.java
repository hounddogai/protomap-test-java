package com.acme.finance.investor.capitalcall.estimate;

public record PercentCapitalCallVarianceAdjuster(double percent) implements CapitalCallVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
