package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardCheckpointEngines {
    private PurchaseCardCheckpointEngines() {}

    public static PurchaseCardCheckpointEngine defaultPurchaseCardCheckpointEngine() {
        return new PurchaseCardCheckpointEngine(
                new ArrayList<>(List.of(
                        new TitlePurchaseCardCheckpointAdjuster(
                                new HashMap<>(Map.of("north", 0.93, "south", 1.21, "online", 1.01))),
                        new CapPurchaseCardCheckpointAdjuster(9299.0),
                        new RoundingPurchaseCardCheckpointAdjuster(0.25))),
                new ArrayList<>(),
                3.7,
                55019.9);
    }
}
