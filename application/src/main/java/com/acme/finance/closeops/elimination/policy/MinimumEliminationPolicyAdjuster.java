package com.acme.finance.closeops.elimination.policy;

public record MinimumEliminationPolicyAdjuster(double minimum) implements EliminationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
