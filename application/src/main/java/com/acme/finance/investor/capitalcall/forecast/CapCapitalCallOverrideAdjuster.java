package com.acme.finance.investor.capitalcall.forecast;

public record CapCapitalCallOverrideAdjuster(double cap) implements CapitalCallOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallOverride item, double value) {
        return Math.min(value, cap);
    }
}
