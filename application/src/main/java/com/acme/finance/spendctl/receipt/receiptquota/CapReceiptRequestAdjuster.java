package com.acme.finance.spendctl.receipt.receiptquota;

public record CapReceiptRequestAdjuster(double cap) implements ReceiptRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptRequest item, double value) {
        return Math.min(value, cap);
    }
}
