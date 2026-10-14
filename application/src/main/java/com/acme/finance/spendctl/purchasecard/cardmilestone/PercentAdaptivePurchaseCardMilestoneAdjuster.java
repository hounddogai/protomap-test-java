package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record PercentAdaptivePurchaseCardMilestoneAdjuster(
        double percent) implements AdaptivePurchaseCardMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptivePurchaseCardMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
