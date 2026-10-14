package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachLedgerAdjuster(double step) implements PolicyBreachLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
