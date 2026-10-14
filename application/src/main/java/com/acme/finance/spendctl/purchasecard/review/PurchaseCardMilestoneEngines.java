package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardMilestoneEngines {
    private PurchaseCardMilestoneEngines() {}

    public static PurchaseCardMilestoneEngine defaultPurchaseCardMilestoneEngine(Registry flags) {
        return new PurchaseCardMilestoneEngine(
                new ArrayList<>(List.of(
                        new PurchaseCardMilestoneRatioOffsetAdjuster(1.38),
                        new RoundingPurchaseCardMilestoneAdjuster(0.1),
                        new CapPurchaseCardMilestoneAdjuster(9243.0),
                        new TieredPurchaseCardMilestoneAdjuster(
                                new ArrayList<>(List.of(1017.0, 4539.0)),
                                new ArrayList<>(List.of(0.97, 1.02))),
                        new FlaggedPurchaseCardMilestoneAdjuster(flags, "purchase-card-milestone-lenient", -0.9),
                        new PercentPurchaseCardMilestoneAdjuster(20.7))),
                new ArrayList<>(),
                3.5,
                35727.0);
    }
}
