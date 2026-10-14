package com.acme.finance.investor.capitalcall.claim;

public record PercentCapitalCallClaimAdjuster(double percent) implements CapitalCallClaimStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
