package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardSlotEngines {
    private PurchaseCardSlotEngines() {}

    public static PurchaseCardSlotEngine defaultPurchaseCardSlotEngine() {
        return new PurchaseCardSlotEngine(
                new ArrayList<>(List.of(
                        new MinimumPurchaseCardSlotAdjuster(4.4),
                        new PercentPurchaseCardSlotAdjuster(-3.9),
                        new RoundingPurchaseCardSlotAdjuster(0.5),
                        new TieredPurchaseCardSlotAdjuster(
                                new ArrayList<>(List.of(428.0, 8081.0)),
                                new ArrayList<>(List.of(0.88, 1.0))))),
                new ArrayList<>(),
                2.1,
                89536.9);
    }
}
