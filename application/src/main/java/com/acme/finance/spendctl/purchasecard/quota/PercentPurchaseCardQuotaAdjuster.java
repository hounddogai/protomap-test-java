package com.acme.finance.spendctl.purchasecard.quota;

public record PercentPurchaseCardQuotaAdjuster(double percent) implements PurchaseCardQuotaModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
