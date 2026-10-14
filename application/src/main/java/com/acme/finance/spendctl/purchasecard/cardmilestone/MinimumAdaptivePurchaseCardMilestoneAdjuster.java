package com.acme.finance.spendctl.purchasecard.cardmilestone;

public record MinimumAdaptivePurchaseCardMilestoneAdjuster(
        double minimum) implements AdaptivePurchaseCardMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptivePurchaseCardMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
