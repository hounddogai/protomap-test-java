package com.acme.finance.spendctl.policybreach.ledger;

public record PercentPolicyBreachScoreAdjuster(double percent) implements PolicyBreachScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
