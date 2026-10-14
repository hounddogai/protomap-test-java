package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingScheduleEngines {
    private WithholdingScheduleEngines() {}

    public static WithholdingScheduleEngine defaultWithholdingScheduleEngine() {
        return new WithholdingScheduleEngine(
                new ArrayList<>(List.of(
                        new MinimumWithholdingScheduleAdjuster(7.7),
                        new CapWithholdingScheduleAdjuster(16933.0),
                        new RoundingWithholdingScheduleAdjuster(0.25),
                        new PercentWithholdingScheduleAdjuster(22.1),
                        new WithholdingScheduleUpdatedAtOffsetAdjuster(1.05),
                        new TieredWithholdingScheduleAdjuster(
                                new ArrayList<>(List.of(6051.0, 6874.0, 8226.0)),
                                new ArrayList<>(List.of(1.17, 0.94, 0.96))))),
                new ArrayList<>(),
                4.2,
                51869.2);
    }
}
