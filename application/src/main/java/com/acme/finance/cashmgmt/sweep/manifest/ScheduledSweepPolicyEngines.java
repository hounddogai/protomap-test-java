package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledSweepPolicyEngines {
    private ScheduledSweepPolicyEngines() {}

    public static ScheduledSweepPolicyEngine defaultScheduledSweepPolicyEngine(Registry flags) {
        return new ScheduledSweepPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledSweepPolicyAdjuster(
                                new ArrayList<>(List.of(769.0, 3300.0, 9003.0, 9596.0)),
                                new ArrayList<>(List.of(0.98, 0.91, 0.85, 1.1))),
                        new LabelScheduledSweepPolicyAdjuster(new HashMap<>(Map.of("central", 0.79, "east", 1.33))),
                        new FlaggedScheduledSweepPolicyAdjuster(flags, "scheduled-sweep-policy-global", 0.3))),
                new ArrayList<>(),
                1.6,
                78594.4);
    }
}
