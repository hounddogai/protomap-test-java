package com.acme.finance.fpna.allocation.checkpoint;

public record PercentDefaultAllocationLedgerAdjuster(double percent) implements DefaultAllocationLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultAllocationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
