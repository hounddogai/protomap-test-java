package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackNexusScheduleEngines {
    private FallbackNexusScheduleEngines() {}

    public static FallbackNexusScheduleEngine defaultFallbackNexusScheduleEngine(Registry flags) {
        return new FallbackNexusScheduleEngine(
                new ArrayList<>(List.of(
                        new UnitFallbackNexusScheduleAdjuster(new HashMap<>(Map.of("central", 0.76))),
                        new RoundingFallbackNexusScheduleAdjuster(5.0),
                        new FlaggedFallbackNexusScheduleAdjuster(flags, "fallback-nexus-schedule-rolling", 7.5),
                        new PercentFallbackNexusScheduleAdjuster(11.1),
                        new CapFallbackNexusScheduleAdjuster(11698.0),
                        new FallbackNexusSchedulePriorityOffsetAdjuster(0.16))),
                new ArrayList<>(),
                3.1,
                9934.1);
    }
}
