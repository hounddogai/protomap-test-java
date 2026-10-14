package com.acme.finance.spendctl.receipt.draft;

public record PercentPendingReceiptAllocationAdjuster(double percent) implements PendingReceiptAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingReceiptAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
