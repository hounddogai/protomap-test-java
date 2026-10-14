package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalScheduleItemEngines {
    private RegionalScheduleItemEngines() {}

    public static RegionalScheduleItemEngine defaultRegionalScheduleItemEngine(Registry flags) {
        return new RegionalScheduleItemEngine(
                new ArrayList<>(List.of(
                        new PercentRegionalScheduleItemAdjuster(6.9),
                        new RegionRegionalScheduleItemAdjuster(new HashMap<>(Map.of("north", 0.87, "central", 1.04))),
                        new FlaggedRegionalScheduleItemAdjuster(flags, "regional-schedule-item-tiered", 3.0),
                        new RegionalScheduleItemExpiresAtOffsetAdjuster(1.08),
                        new TieredRegionalScheduleItemAdjuster(
                                new ArrayList<>(List.of(1954.0, 5612.0)),
                                new ArrayList<>(List.of(0.92, 1.01))),
                        new RoundingRegionalScheduleItemAdjuster(0.5))),
                new ArrayList<>(),
                3.6,
                20697.0);
    }
}
