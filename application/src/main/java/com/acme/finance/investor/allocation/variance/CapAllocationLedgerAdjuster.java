package com.acme.finance.investor.allocation.variance;

public record CapAllocationLedgerAdjuster(double cap) implements AllocationLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        return Math.min(value, cap);
    }
}
