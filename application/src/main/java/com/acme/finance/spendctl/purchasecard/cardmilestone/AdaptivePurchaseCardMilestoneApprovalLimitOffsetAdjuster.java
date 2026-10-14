package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record AdaptivePurchaseCardMilestoneApprovalLimitOffsetAdjuster(
        double weight) implements AdaptivePurchaseCardMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(AdaptivePurchaseCardMilestone item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
