package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryPurchaseCardScheduleEngines {
    private PrimaryPurchaseCardScheduleEngines() {}

    public static PrimaryPurchaseCardScheduleEngine defaultPrimaryPurchaseCardScheduleEngine(Registry flags) {
        return new PrimaryPurchaseCardScheduleEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryPurchaseCardScheduleAdjuster(18.8),
                        new FlaggedPrimaryPurchaseCardScheduleAdjuster(flags, "primary-purchase-card-schedule-capped", 6.8),
                        new RoundingPrimaryPurchaseCardScheduleAdjuster(0.5))),
                new ArrayList<>(),
                0.8,
                12083.3);
    }
}
