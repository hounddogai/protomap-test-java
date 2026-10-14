package com.acme.finance.spendctl.receipt.quota;

public record CapReceiptQuotaAdjuster(double cap) implements ReceiptQuotaStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptQuota item, double value) {
        return Math.min(value, cap);
    }
}
