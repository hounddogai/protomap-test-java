package com.acme.finance.spendctl.receipt.draft;

public record CapPendingReceiptAllocationAdjuster(double cap) implements PendingReceiptAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingReceiptAllocation item, double value) {
        return Math.min(value, cap);
    }
}
