package com.acme.finance.spendctl.policybreach.breachforecast;

public record PercentPolicyBreachTierAdjuster(double percent) implements PolicyBreachTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
