package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledDeferralAssignmentEngines {
    private ScheduledDeferralAssignmentEngines() {}

    public static ScheduledDeferralAssignmentEngine defaultScheduledDeferralAssignmentEngine(Registry flags) {
        return new ScheduledDeferralAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledDeferralAssignmentAdjuster(45.0),
                        new RegionScheduledDeferralAssignmentAdjuster(
                                new HashMap<>(Map.of("online", 1.37, "north", 0.75, "central", 1.07))),
                        new TieredScheduledDeferralAssignmentAdjuster(
                                new ArrayList<>(List.of(174.0, 488.0, 3418.0, 4690.0)),
                                new ArrayList<>(List.of(0.94, 1.16, 0.95, 1.12))),
                        new CapScheduledDeferralAssignmentAdjuster(14973.0),
                        new FlaggedScheduledDeferralAssignmentAdjuster(flags, "scheduled-deferral-assignment-regional", -2.3),
                        new PercentScheduledDeferralAssignmentAdjuster(-5.3))),
                new ArrayList<>(),
                1.5,
                71999.6);
    }
}
