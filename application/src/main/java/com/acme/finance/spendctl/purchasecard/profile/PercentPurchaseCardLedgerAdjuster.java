package com.acme.finance.spendctl.purchasecard.profile;

public record PercentPurchaseCardLedgerAdjuster(double percent) implements PurchaseCardLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
