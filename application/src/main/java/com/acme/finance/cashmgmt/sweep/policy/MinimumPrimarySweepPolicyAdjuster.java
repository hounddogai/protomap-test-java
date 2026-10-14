package com.acme.finance.cashmgmt.sweep.policy;

public record MinimumPrimarySweepPolicyAdjuster(double minimum) implements PrimarySweepPolicyStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimarySweepPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
