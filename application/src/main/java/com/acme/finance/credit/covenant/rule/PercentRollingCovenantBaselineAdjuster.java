package com.acme.finance.credit.covenant.rule;

public record PercentRollingCovenantBaselineAdjuster(double percent) implements RollingCovenantBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingCovenantBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
