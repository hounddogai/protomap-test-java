package com.acme.finance.spendctl.receipt.receiptallocation;

public record LegacyReceiptAllocationAmountOffsetAdjuster(double weight) implements LegacyReceiptAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(LegacyReceiptAllocation item, double value) {
        return value + item.getAmount() * weight;
    }
}
