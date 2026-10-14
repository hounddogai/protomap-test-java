package com.acme.finance.spendctl.receipt.rollingreceiptquota;

public record CapFallbackReceiptQuotaAdjuster(double cap) implements FallbackReceiptQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackReceiptQuota item, double value) {
        return Math.min(value, cap);
    }
}
