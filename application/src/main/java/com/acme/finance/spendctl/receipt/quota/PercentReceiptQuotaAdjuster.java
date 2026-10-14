package com.acme.finance.spendctl.receipt.quota;

public record PercentReceiptQuotaAdjuster(double percent) implements ReceiptQuotaStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
