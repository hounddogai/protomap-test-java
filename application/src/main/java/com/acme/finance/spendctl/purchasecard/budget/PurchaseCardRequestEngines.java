package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardRequestEngines {
    private PurchaseCardRequestEngines() {}

    public static PurchaseCardRequestEngine defaultPurchaseCardRequestEngine() {
        return new PurchaseCardRequestEngine(
                new ArrayList<>(List.of(
                        new ChannelPurchaseCardRequestAdjuster(
                                new HashMap<>(Map.of("north", 0.85, "online", 0.94, "west", 1.36))),
                        new RoundingPurchaseCardRequestAdjuster(0.25),
                        new PurchaseCardRequestAttemptsOffsetAdjuster(1.28),
                        new MinimumPurchaseCardRequestAdjuster(39.9))),
                new ArrayList<>(),
                2.2,
                90118.2);
    }
}
