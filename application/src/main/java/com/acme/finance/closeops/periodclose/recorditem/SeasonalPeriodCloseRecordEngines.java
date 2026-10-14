package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalPeriodCloseRecordEngines {
    private SeasonalPeriodCloseRecordEngines() {}

    public static SeasonalPeriodCloseRecordEngine defaultSeasonalPeriodCloseRecordEngine(Registry flags) {
        return new SeasonalPeriodCloseRecordEngine(
                new ArrayList<>(List.of(
                        new CapSeasonalPeriodCloseRecordAdjuster(49718.0),
                        new FlaggedSeasonalPeriodCloseRecordAdjuster(flags, "seasonal-period-close-record-fallback", -9.2),
                        new SeasonalPeriodCloseRecordWeightOffsetAdjuster(1.01),
                        new TieredSeasonalPeriodCloseRecordAdjuster(
                                new ArrayList<>(List.of(1515.0, 9141.0)),
                                new ArrayList<>(List.of(0.94, 1.02))))),
                new ArrayList<>(),
                0.4,
                29295.9);
    }
}
