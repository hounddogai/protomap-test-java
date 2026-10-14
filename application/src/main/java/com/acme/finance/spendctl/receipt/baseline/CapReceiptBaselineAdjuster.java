package com.acme.finance.spendctl.receipt.baseline;

public record CapReceiptBaselineAdjuster(double cap) implements ReceiptBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptBaseline item, double value) {
        return Math.min(value, cap);
    }
}
