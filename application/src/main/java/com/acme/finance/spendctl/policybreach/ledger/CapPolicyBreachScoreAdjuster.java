package com.acme.finance.spendctl.policybreach.ledger;

public record CapPolicyBreachScoreAdjuster(double cap) implements PolicyBreachScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachScore item, double value) {
        return Math.min(value, cap);
    }
}
