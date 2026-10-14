package com.acme.finance.spendctl.purchasecard.review;

public record PercentPurchaseCardMilestoneAdjuster(double percent) implements PurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
