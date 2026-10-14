package com.acme.finance.spendctl.receipt.notice;

public record CapDefaultReceiptTemplateAdjuster(double cap) implements DefaultReceiptTemplateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultReceiptTemplate item, double value) {
        return Math.min(value, cap);
    }
}
