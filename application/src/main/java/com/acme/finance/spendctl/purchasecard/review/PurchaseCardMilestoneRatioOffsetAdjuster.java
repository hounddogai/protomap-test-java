package com.acme.finance.spendctl.purchasecard.review;

public record PurchaseCardMilestoneRatioOffsetAdjuster(double weight) implements PurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardMilestone item, double value) {
        return value + item.getRatio() * weight;
    }
}
