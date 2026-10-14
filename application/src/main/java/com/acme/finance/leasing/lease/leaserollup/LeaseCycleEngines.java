package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseCycleEngines {
    private LeaseCycleEngines() {}

    public static LeaseCycleEngine defaultLeaseCycleEngine(Registry flags) {
        return new LeaseCycleEngine(
                new ArrayList<>(List.of(
                        new ChannelLeaseCycleAdjuster(new HashMap<>(Map.of("east", 1.37, "online", 0.94, "north", 0.81))),
                        new PercentLeaseCycleAdjuster(23.7),
                        new LeaseCycleAttemptsOffsetAdjuster(0.87),
                        new CapLeaseCycleAdjuster(14193.0),
                        new FlaggedLeaseCycleAdjuster(flags, "lease-cycle-manual", -6.0),
                        new RoundingLeaseCycleAdjuster(0.25))),
                new ArrayList<>(),
                2.2,
                35501.6);
    }
}
