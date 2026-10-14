package com.acme.finance.investor.capitalcall.policy;

public record PercentCapitalCallRollupAdjuster(double percent) implements CapitalCallRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
