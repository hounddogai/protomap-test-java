package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptivePurchaseCardMilestoneEngines {
    private AdaptivePurchaseCardMilestoneEngines() {}

    public static AdaptivePurchaseCardMilestoneEngine defaultAdaptivePurchaseCardMilestoneEngine() {
        return new AdaptivePurchaseCardMilestoneEngine(
                new ArrayList<>(List.of(
                        new AdaptivePurchaseCardMilestoneApprovalLimitOffsetAdjuster(1.55),
                        new PercentAdaptivePurchaseCardMilestoneAdjuster(-3.8),
                        new CategoryAdaptivePurchaseCardMilestoneAdjuster(
                                new HashMap<>(Map.of("north", 0.84, "south", 1.06, "east", 1.15))),
                        new MinimumAdaptivePurchaseCardMilestoneAdjuster(6.0),
                        new RoundingAdaptivePurchaseCardMilestoneAdjuster(0.5))),
                new ArrayList<>(),
                0.9,
                88621.3);
    }
}
