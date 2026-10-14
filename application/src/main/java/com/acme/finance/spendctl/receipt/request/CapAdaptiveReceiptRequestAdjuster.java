package com.acme.finance.spendctl.receipt.request;

public record CapAdaptiveReceiptRequestAdjuster(double cap) implements AdaptiveReceiptRequestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveReceiptRequest item, double value) {
        return Math.min(value, cap);
    }
}
