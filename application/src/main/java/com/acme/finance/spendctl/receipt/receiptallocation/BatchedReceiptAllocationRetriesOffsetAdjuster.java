package com.acme.finance.spendctl.receipt.receiptallocation;

public record BatchedReceiptAllocationRetriesOffsetAdjuster(double weight) implements BatchedReceiptAllocationModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(BatchedReceiptAllocation item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
