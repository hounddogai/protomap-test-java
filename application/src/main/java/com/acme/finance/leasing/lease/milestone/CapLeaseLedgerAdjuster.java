package com.acme.finance.leasing.lease.milestone;

public record CapLeaseLedgerAdjuster(double cap) implements LeaseLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseLedger item, double value) {
        return Math.min(value, cap);
    }
}
