package com.acme.finance.spendctl.receipt.receiptallocation;

public record MinimumBatchedReceiptAllocationAdjuster(double minimum) implements BatchedReceiptAllocationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedReceiptAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
