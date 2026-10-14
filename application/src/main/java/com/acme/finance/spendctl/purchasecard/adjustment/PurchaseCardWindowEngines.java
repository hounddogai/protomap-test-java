package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardWindowEngines {
    private PurchaseCardWindowEngines() {}

    public static PurchaseCardWindowEngine defaultPurchaseCardWindowEngine() {
        return new PurchaseCardWindowEngine(
                new ArrayList<>(List.of(
                        new TieredPurchaseCardWindowAdjuster(
                                new ArrayList<>(List.of(3127.0, 6252.0, 9103.0)),
                                new ArrayList<>(List.of(1.02, 0.87, 0.81))),
                        new PurchaseCardWindowPriorityOffsetAdjuster(0.54),
                        new CapPurchaseCardWindowAdjuster(3227.0),
                        new RoundingPurchaseCardWindowAdjuster(0.25))),
                new ArrayList<>(),
                3.6,
                23682.0);
    }
}
