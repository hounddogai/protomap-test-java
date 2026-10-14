package com.acme.finance.investor.capitalcall.tier;

public record CapCapitalCallTierAdjuster(double cap) implements CapitalCallTierStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallTier item, double value) {
        return Math.min(value, cap);
    }
}
