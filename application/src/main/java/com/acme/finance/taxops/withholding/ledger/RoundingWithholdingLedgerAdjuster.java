package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingLedgerAdjuster(double step) implements WithholdingLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
