package com.acme.finance.spendctl.receipt.allocation;

public record ReceiptScoreWindowDaysOffsetAdjuster(double weight) implements ReceiptScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(ReceiptScore item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
