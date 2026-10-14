package com.acme.finance.spendctl.receipt.batch;

public record CapDefaultReceiptBundleAdjuster(double cap) implements DefaultReceiptBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultReceiptBundle item, double value) {
        return Math.min(value, cap);
    }
}
