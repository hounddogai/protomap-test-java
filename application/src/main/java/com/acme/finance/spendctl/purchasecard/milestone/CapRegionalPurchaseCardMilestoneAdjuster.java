package com.acme.finance.spendctl.purchasecard.milestone;

public record CapRegionalPurchaseCardMilestoneAdjuster(double cap) implements RegionalPurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalPurchaseCardMilestone item, double value) {
        return Math.min(value, cap);
    }
}
