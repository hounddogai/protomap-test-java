package com.acme.finance.spendctl.receipt.receiptallocation;

public record PercentBatchedReceiptAllocationAdjuster(double percent) implements BatchedReceiptAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedReceiptAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
