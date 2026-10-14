package com.acme.finance.taxops.filing.filingentry;

public record CapFilingSnapshotAdjuster(double cap) implements FilingSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
