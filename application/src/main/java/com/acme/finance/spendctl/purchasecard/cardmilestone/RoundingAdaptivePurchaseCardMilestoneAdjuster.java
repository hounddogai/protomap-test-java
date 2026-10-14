package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptivePurchaseCardMilestoneAdjuster(
        double step) implements AdaptivePurchaseCardMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptivePurchaseCardMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
