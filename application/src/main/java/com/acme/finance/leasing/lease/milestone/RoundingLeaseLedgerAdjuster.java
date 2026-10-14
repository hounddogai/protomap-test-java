package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseLedgerAdjuster(double step) implements LeaseLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
