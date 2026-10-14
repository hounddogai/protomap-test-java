package com.acme.finance.investor.capitalcall.estimate;

public record CapCapitalCallVarianceAdjuster(double cap) implements CapitalCallVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallVariance item, double value) {
        return Math.min(value, cap);
    }
}
