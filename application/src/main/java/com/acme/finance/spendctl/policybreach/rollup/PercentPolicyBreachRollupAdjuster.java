package com.acme.finance.spendctl.policybreach.rollup;

public record PercentPolicyBreachRollupAdjuster(double percent) implements PolicyBreachRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
