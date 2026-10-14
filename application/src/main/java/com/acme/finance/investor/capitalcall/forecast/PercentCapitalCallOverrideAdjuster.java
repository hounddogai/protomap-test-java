package com.acme.finance.investor.capitalcall.forecast;

public record PercentCapitalCallOverrideAdjuster(double percent) implements CapitalCallOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
