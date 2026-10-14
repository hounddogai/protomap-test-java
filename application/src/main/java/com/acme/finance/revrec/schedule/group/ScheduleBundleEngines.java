package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleBundleEngines {
    private ScheduleBundleEngines() {}

    public static ScheduleBundleEngine defaultScheduleBundleEngine(Registry flags) {
        return new ScheduleBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduleBundleAdjuster(flags, "schedule-bundle-capped", 6.3),
                        new RoundingScheduleBundleAdjuster(0.05),
                        new TieredScheduleBundleAdjuster(
                                new ArrayList<>(List.of(7057.0, 7296.0, 7446.0, 8214.0)),
                                new ArrayList<>(List.of(0.91, 0.83, 0.86, 0.97))),
                        new SourceScheduleBundleAdjuster(new HashMap<>(Map.of("central", 1.24, "south", 1.06))),
                        new MinimumScheduleBundleAdjuster(46.8))),
                new ArrayList<>(),
                2.5,
                5347.2);
    }
}
