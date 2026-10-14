package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavScheduleEngines {
    private NavScheduleEngines() {}

    public static NavScheduleEngine defaultNavScheduleEngine(Registry flags) {
        return new NavScheduleEngine(
                new ArrayList<>(List.of(
                        new NavScheduleCostOffsetAdjuster(1.85),
                        new SegmentNavScheduleAdjuster(new HashMap<>(Map.of("retail", 0.91, "south", 0.8))),
                        new MinimumNavScheduleAdjuster(47.1),
                        new PercentNavScheduleAdjuster(-5.6),
                        new FlaggedNavScheduleAdjuster(flags, "nav-schedule-global", 0.6))),
                new ArrayList<>(),
                2.5,
                69183.9);
    }
}
