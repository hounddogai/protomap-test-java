package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardMilestoneAdjuster(double step) implements PurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
