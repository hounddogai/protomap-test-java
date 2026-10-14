package com.acme.finance.spendctl.purchasecard.milestone;

public record RegionalPurchaseCardMilestoneInterestRateOffsetAdjuster(
        double weight) implements RegionalPurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(RegionalPurchaseCardMilestone item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
