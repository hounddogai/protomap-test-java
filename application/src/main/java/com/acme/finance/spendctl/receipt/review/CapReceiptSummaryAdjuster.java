package com.acme.finance.spendctl.receipt.review;

public record CapReceiptSummaryAdjuster(double cap) implements ReceiptSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptSummary item, double value) {
        return Math.min(value, cap);
    }
}
