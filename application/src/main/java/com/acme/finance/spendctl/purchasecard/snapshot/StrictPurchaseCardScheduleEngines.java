package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictPurchaseCardScheduleEngines {
    private StrictPurchaseCardScheduleEngines() {}

    public static StrictPurchaseCardScheduleEngine defaultStrictPurchaseCardScheduleEngine(Registry flags) {
        return new StrictPurchaseCardScheduleEngine(
                new ArrayList<>(List.of(
                        new TieredStrictPurchaseCardScheduleAdjuster(
                                new ArrayList<>(List.of(194.0, 3892.0, 8166.0)),
                                new ArrayList<>(List.of(0.91, 1.06, 0.99))),
                        new PercentStrictPurchaseCardScheduleAdjuster(-2.6),
                        new MinimumStrictPurchaseCardScheduleAdjuster(0.1),
                        new CapStrictPurchaseCardScheduleAdjuster(7665.0),
                        new FlaggedStrictPurchaseCardScheduleAdjuster(flags, "strict-purchase-card-schedule-manual", 8.5))),
                new ArrayList<>(),
                1.1,
                6737.9);
    }
}
