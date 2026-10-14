package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPurchaseCardMilestoneEngines {
    private RegionalPurchaseCardMilestoneEngines() {}

    public static RegionalPurchaseCardMilestoneEngine defaultRegionalPurchaseCardMilestoneEngine() {
        return new RegionalPurchaseCardMilestoneEngine(
                new ArrayList<>(List.of(
                        new CapRegionalPurchaseCardMilestoneAdjuster(38479.0),
                        new RegionalPurchaseCardMilestoneInterestRateOffsetAdjuster(1.05),
                        new RoundingRegionalPurchaseCardMilestoneAdjuster(5.0))),
                new ArrayList<>(),
                0.4,
                52207.7);
    }
}
