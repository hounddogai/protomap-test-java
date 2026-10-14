package com.acme.finance.spendctl.policybreach.ledger;

public record CapPolicyBreachAdjustmentAdjuster(double cap) implements PolicyBreachAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
