package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultPurchaseCardScheduleEngines {
    private DefaultPurchaseCardScheduleEngines() {}

    public static DefaultPurchaseCardScheduleEngine defaultDefaultPurchaseCardScheduleEngine(Registry flags) {
        return new DefaultPurchaseCardScheduleEngine(
                new ArrayList<>(List.of(
                        new FlaggedDefaultPurchaseCardScheduleAdjuster(flags, "default-purchase-card-schedule-pending", 2.2),
                        new CapDefaultPurchaseCardScheduleAdjuster(44886.0),
                        new TieredDefaultPurchaseCardScheduleAdjuster(
                                new ArrayList<>(List.of(1234.0, 6302.0)),
                                new ArrayList<>(List.of(1.07, 0.89))),
                        new RoundingDefaultPurchaseCardScheduleAdjuster(1.0),
                        new DefaultPurchaseCardScheduleInterestRateOffsetAdjuster(1.31))),
                new ArrayList<>(),
                1.7,
                45877.0);
    }
}
