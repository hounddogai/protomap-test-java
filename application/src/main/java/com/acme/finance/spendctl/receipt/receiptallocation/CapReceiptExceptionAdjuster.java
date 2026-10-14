package com.acme.finance.spendctl.receipt.receiptallocation;

public record CapReceiptExceptionAdjuster(double cap) implements ReceiptExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptException item, double value) {
        return Math.min(value, cap);
    }
}
