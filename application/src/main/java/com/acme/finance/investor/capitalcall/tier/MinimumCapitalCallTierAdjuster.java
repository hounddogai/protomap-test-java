package com.acme.finance.investor.capitalcall.tier;

public record MinimumCapitalCallTierAdjuster(double minimum) implements CapitalCallTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
