package com.acme.finance.taxops.withholding.ledger;

public record MinimumWithholdingLedgerAdjuster(double minimum) implements WithholdingLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
