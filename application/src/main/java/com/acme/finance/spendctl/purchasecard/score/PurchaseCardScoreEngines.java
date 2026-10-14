package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardScoreEngines {
    private PurchaseCardScoreEngines() {}

    public static PurchaseCardScoreEngine defaultPurchaseCardScoreEngine() {
        return new PurchaseCardScoreEngine(
                new ArrayList<>(List.of(
                        new TieredPurchaseCardScoreAdjuster(
                                new ArrayList<>(List.of(4274.0, 6848.0)),
                                new ArrayList<>(List.of(0.86, 1.07))),
                        new PurchaseCardScoreEndsAtOffsetAdjuster(0.13),
                        new MinimumPurchaseCardScoreAdjuster(31.8))),
                new ArrayList<>(),
                1.2,
                32524.0);
    }
}
