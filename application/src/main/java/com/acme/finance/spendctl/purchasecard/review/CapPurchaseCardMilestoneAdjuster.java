package com.acme.finance.spendctl.purchasecard.review;

public record CapPurchaseCardMilestoneAdjuster(double cap) implements PurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardMilestone item, double value) {
        return Math.min(value, cap);
    }
}
