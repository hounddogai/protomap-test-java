package com.acme.finance.spendctl.receipt.bundle;

public record CapReceiptMetricAdjuster(double cap) implements ReceiptMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptMetric item, double value) {
        return Math.min(value, cap);
    }
}
