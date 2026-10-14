package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalLeaseScheduleEngines {
    private SeasonalLeaseScheduleEngines() {}

    public static SeasonalLeaseScheduleEngine defaultSeasonalLeaseScheduleEngine(Registry flags) {
        return new SeasonalLeaseScheduleEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalLeaseScheduleAdjuster(flags, "seasonal-lease-schedule-seasonal", -8.0),
                        new TieredSeasonalLeaseScheduleAdjuster(
                                new ArrayList<>(List.of(436.0, 1021.0, 1809.0, 4149.0)),
                                new ArrayList<>(List.of(0.83, 0.91, 0.86, 0.98))),
                        new CapSeasonalLeaseScheduleAdjuster(47443.0),
                        new SeasonalLeaseScheduleGraceDaysOffsetAdjuster(1.16),
                        new PercentSeasonalLeaseScheduleAdjuster(4.5),
                        new LabelSeasonalLeaseScheduleAdjuster(new HashMap<>(Map.of("east", 1.17, "north", 1.07))))),
                new ArrayList<>(),
                4.3,
                91735.3);
    }
}
