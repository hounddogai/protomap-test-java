package com.acme.finance.taxops.withholding.ledger;

public record CapWithholdingLedgerAdjuster(double cap) implements WithholdingLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingLedger item, double value) {
        return Math.min(value, cap);
    }
}
