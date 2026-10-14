package com.acme.finance.investor.capitalcall.forecast;

public record CapLegacyCapitalCallVarianceAdjuster(double cap) implements LegacyCapitalCallVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyCapitalCallVariance item, double value) {
        return Math.min(value, cap);
    }
}
