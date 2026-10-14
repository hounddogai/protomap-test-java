package com.acme.finance.investor.capitalcall.forecast;

public record MinimumLegacyCapitalCallVarianceAdjuster(double minimum) implements LegacyCapitalCallVarianceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCapitalCallVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
