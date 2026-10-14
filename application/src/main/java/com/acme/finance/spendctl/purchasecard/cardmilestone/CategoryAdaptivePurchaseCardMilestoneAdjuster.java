package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.Map;

public record CategoryAdaptivePurchaseCardMilestoneAdjuster(
        Map<String, Double> factors) implements AdaptivePurchaseCardMilestoneModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AdaptivePurchaseCardMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
