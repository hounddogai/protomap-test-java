package com.acme.finance.spendctl.policybreach.ledger;

public record MinimumPolicyBreachScoreAdjuster(double minimum) implements PolicyBreachScoreStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
