package com.acme.finance.spendctl.purchasecard.assignment;

public record PercentPurchaseCardPolicyAdjuster(double percent) implements PurchaseCardPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
