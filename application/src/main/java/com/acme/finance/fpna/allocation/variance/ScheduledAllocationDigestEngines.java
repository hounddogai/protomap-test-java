package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledAllocationDigestEngines {
    private ScheduledAllocationDigestEngines() {}

    public static ScheduledAllocationDigestEngine defaultScheduledAllocationDigestEngine(Registry flags) {
        return new ScheduledAllocationDigestEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledAllocationDigestAdjuster(5.0),
                        new MinimumScheduledAllocationDigestAdjuster(0.4),
                        new FlaggedScheduledAllocationDigestAdjuster(flags, "scheduled-allocation-digest-regional", 1.0),
                        new NameScheduledAllocationDigestAdjuster(new HashMap<>(Map.of("online", 1.22))),
                        new CapScheduledAllocationDigestAdjuster(24101.0))),
                new ArrayList<>(),
                4.5,
                95291.5);
    }
}
