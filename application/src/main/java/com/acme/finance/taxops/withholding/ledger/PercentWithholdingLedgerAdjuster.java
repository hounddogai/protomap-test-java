package com.acme.finance.taxops.withholding.ledger;

public record PercentWithholdingLedgerAdjuster(double percent) implements WithholdingLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
