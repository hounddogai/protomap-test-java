package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleClaimEngines {
    private ScheduleClaimEngines() {}

    public static ScheduleClaimEngine defaultScheduleClaimEngine(Registry flags) {
        return new ScheduleClaimEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduleClaimAdjuster(flags, "schedule-claim-lenient", -4.7),
                        new TieredScheduleClaimAdjuster(
                                new ArrayList<>(List.of(1006.0, 7439.0)),
                                new ArrayList<>(List.of(0.86, 1.19))),
                        new MinimumScheduleClaimAdjuster(37.5),
                        new TitleScheduleClaimAdjuster(new HashMap<>(Map.of("south", 1.0, "north", 1.39, "central", 1.26))))),
                new ArrayList<>(),
                4.4,
                67576.9);
    }
}
