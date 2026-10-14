package com.acme.finance.investor.capitalcall.policy;

public record PercentCapitalCallBundleAdjuster(double percent) implements CapitalCallBundleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
