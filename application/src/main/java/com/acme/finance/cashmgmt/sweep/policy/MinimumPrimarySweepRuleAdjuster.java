package com.acme.finance.cashmgmt.sweep.policy;

public record MinimumPrimarySweepRuleAdjuster(double minimum) implements PrimarySweepRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimarySweepRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
