package com.acme.finance.spendctl.purchasecard.policy;

public record MinimumPendingPurchaseCardPolicyAdjuster(double minimum) implements PendingPurchaseCardPolicyStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingPurchaseCardPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
