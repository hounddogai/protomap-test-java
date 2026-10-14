package com.acme.finance.leasing.lease.milestone;

public record PercentLeaseLedgerAdjuster(double percent) implements LeaseLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
