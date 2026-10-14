package com.acme.finance.investor.allocation.item;

public record CapManualAllocationLedgerAdjuster(double cap) implements ManualAllocationLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualAllocationLedger item, double value) {
        return Math.min(value, cap);
    }
}
