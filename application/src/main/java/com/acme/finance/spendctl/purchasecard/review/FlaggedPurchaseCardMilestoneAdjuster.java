package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPurchaseCardMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements PurchaseCardMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PurchaseCardMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
