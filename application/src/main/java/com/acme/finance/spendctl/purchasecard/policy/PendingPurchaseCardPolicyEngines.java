package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public final class PendingPurchaseCardPolicyEngines {
    private PendingPurchaseCardPolicyEngines() {}

    public static PendingPurchaseCardPolicyEngine defaultPendingPurchaseCardPolicyEngine() {
        return new PendingPurchaseCardPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentPendingPurchaseCardPolicyAdjuster(-19.6),
                        new RoundingPendingPurchaseCardPolicyAdjuster(0.05),
                        new MinimumPendingPurchaseCardPolicyAdjuster(44.0),
                        new PendingPurchaseCardPolicyCreatedAtOffsetAdjuster(1.19))),
                new ArrayList<>(),
                4.3,
                25045.6);
    }
}
