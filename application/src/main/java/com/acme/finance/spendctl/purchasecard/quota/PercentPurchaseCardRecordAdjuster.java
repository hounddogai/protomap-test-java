package com.acme.finance.spendctl.purchasecard.quota;

public record PercentPurchaseCardRecordAdjuster(double percent) implements PurchaseCardRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
