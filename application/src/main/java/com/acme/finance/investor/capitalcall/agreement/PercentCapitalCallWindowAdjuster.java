package com.acme.finance.investor.capitalcall.agreement;

public record PercentCapitalCallWindowAdjuster(double percent) implements CapitalCallWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
