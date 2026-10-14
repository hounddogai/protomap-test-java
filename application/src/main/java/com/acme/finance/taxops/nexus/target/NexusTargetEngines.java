package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusTargetEngines {
    private NexusTargetEngines() {}

    public static NexusTargetEngine defaultNexusTargetEngine() {
        return new NexusTargetEngine(
                new ArrayList<>(List.of(
                        new RoundingNexusTargetAdjuster(0.5),
                        new MinimumNexusTargetAdjuster(9.4),
                        new ChannelNexusTargetAdjuster(new HashMap<>(Map.of("south", 0.96, "online", 0.75))),
                        new CapNexusTargetAdjuster(24282.0),
                        new TieredNexusTargetAdjuster(
                                new ArrayList<>(List.of(3854.0, 4417.0, 8500.0)),
                                new ArrayList<>(List.of(0.97, 0.93, 1.13))),
                        new PercentNexusTargetAdjuster(15.8))),
                new ArrayList<>(),
                1.4,
                8362.3);
    }
}
