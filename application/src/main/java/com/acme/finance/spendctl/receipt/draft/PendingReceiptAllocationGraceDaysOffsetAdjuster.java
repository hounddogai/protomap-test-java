package com.acme.finance.spendctl.receipt.draft;

public record PendingReceiptAllocationGraceDaysOffsetAdjuster(double weight) implements PendingReceiptAllocationStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(PendingReceiptAllocation item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
