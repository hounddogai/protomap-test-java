package com.acme.finance.spendctl.purchasecard.policy;

public record PercentPendingPurchaseCardPolicyAdjuster(double percent) implements PendingPurchaseCardPolicyStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingPurchaseCardPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
