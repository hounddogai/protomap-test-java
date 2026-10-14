package com.acme.finance.fpna.allocation.notice;

public record CapAllocationLedgerAdjuster(double cap) implements AllocationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        return Math.min(value, cap);
    }
}
