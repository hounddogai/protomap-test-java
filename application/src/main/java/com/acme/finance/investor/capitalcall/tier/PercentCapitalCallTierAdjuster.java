package com.acme.finance.investor.capitalcall.tier;

public record PercentCapitalCallTierAdjuster(double percent) implements CapitalCallTierStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
