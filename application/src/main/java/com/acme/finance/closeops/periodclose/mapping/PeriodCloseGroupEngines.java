package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseGroupEngines {
    private PeriodCloseGroupEngines() {}

    public static PeriodCloseGroupEngine defaultPeriodCloseGroupEngine(Registry flags) {
        return new PeriodCloseGroupEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseGroupAdjuster(
                                new ArrayList<>(List.of(1306.0, 2657.0, 4639.0, 9438.0)),
                                new ArrayList<>(List.of(0.86, 1.05, 1.01, 1.08))),
                        new FlaggedPeriodCloseGroupAdjuster(flags, "period-close-group-tiered", 8.8),
                        new PeriodCloseGroupCreatedAtOffsetAdjuster(1.2),
                        new PercentPeriodCloseGroupAdjuster(-22.9),
                        new MinimumPeriodCloseGroupAdjuster(43.2))),
                new ArrayList<>(),
                3.0,
                83358.6);
    }
}
