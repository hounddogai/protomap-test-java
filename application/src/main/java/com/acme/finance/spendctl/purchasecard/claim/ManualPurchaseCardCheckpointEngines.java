package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualPurchaseCardCheckpointEngines {
    private ManualPurchaseCardCheckpointEngines() {}

    public static ManualPurchaseCardCheckpointEngine defaultManualPurchaseCardCheckpointEngine() {
        return new ManualPurchaseCardCheckpointEngine(
                new ArrayList<>(List.of(
                        new MinimumManualPurchaseCardCheckpointAdjuster(13.2),
                        new PercentManualPurchaseCardCheckpointAdjuster(-14.9),
                        new ManualPurchaseCardCheckpointBudgetOffsetAdjuster(0.01),
                        new TieredManualPurchaseCardCheckpointAdjuster(
                                new ArrayList<>(List.of(4430.0, 4786.0)),
                                new ArrayList<>(List.of(0.88, 0.97))),
                        new TitleManualPurchaseCardCheckpointAdjuster(new HashMap<>(Map.of("central", 0.86, "west", 0.74))))),
                new ArrayList<>(),
                0.0,
                68717.8);
    }
}
