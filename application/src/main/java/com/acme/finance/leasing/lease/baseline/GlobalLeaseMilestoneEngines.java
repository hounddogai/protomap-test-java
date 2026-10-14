package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalLeaseMilestoneEngines {
    private GlobalLeaseMilestoneEngines() {}

    public static GlobalLeaseMilestoneEngine defaultGlobalLeaseMilestoneEngine() {
        return new GlobalLeaseMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalLeaseMilestoneAdjuster(
                                new ArrayList<>(List.of(209.0, 4385.0, 7575.0, 8389.0)),
                                new ArrayList<>(List.of(1.16, 0.82, 1.03, 1.12))),
                        new PercentGlobalLeaseMilestoneAdjuster(12.7),
                        new LabelGlobalLeaseMilestoneAdjuster(new HashMap<>(Map.of("west", 1.37, "central", 1.02))))),
                new ArrayList<>(),
                0.7,
                11821.2);
    }
}
