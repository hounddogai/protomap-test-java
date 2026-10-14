package com.acme.finance.spendctl.policybreach.ledger;

public record PercentPolicyBreachLedgerAdjuster(double percent) implements PolicyBreachLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
