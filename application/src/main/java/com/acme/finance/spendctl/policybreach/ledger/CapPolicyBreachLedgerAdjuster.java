package com.acme.finance.spendctl.policybreach.ledger;

public record CapPolicyBreachLedgerAdjuster(double cap) implements PolicyBreachLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachLedger item, double value) {
        return Math.min(value, cap);
    }
}
