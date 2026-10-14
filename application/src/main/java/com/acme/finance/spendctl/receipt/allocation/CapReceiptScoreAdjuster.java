package com.acme.finance.spendctl.receipt.allocation;

public record CapReceiptScoreAdjuster(double cap) implements ReceiptScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptScore item, double value) {
        return Math.min(value, cap);
    }
}
