package com.acme.finance.investor.capitalcall.variance;

public record CapAdaptiveCapitalCallVarianceAdjuster(double cap) implements AdaptiveCapitalCallVarianceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveCapitalCallVariance item, double value) {
        return Math.min(value, cap);
    }
}
