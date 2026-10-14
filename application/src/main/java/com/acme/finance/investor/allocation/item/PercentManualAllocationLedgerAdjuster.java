package com.acme.finance.investor.allocation.item;

public record PercentManualAllocationLedgerAdjuster(double percent) implements ManualAllocationLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualAllocationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
