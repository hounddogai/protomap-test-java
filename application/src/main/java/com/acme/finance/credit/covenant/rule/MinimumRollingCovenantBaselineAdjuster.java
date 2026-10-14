package com.acme.finance.credit.covenant.rule;

public record MinimumRollingCovenantBaselineAdjuster(double minimum) implements RollingCovenantBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingCovenantBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
