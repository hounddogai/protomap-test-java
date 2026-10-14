package com.acme.finance.investor.capitalcall.policy;

public record MinimumCapitalCallRollupAdjuster(double minimum) implements CapitalCallRollupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
