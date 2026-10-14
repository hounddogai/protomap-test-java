package com.acme.finance.spendctl.receipt.receiptagreement;

public record CapReceiptEstimateAdjuster(double cap) implements ReceiptEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptEstimate item, double value) {
        return Math.min(value, cap);
    }
}
