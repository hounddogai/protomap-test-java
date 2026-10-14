package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalPurchaseCardMilestoneAdjuster(
        double step) implements RegionalPurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalPurchaseCardMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
