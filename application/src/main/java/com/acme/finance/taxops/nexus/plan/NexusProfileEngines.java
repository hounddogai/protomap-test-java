package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusProfileEngines {
    private NexusProfileEngines() {}

    public static NexusProfileEngine defaultNexusProfileEngine(Registry flags) {
        return new NexusProfileEngine(
                new ArrayList<>(List.of(
                        new LabelNexusProfileAdjuster(new HashMap<>(Map.of("south", 0.91))),
                        new RoundingNexusProfileAdjuster(5.0),
                        new FlaggedNexusProfileAdjuster(flags, "nexus-profile-capped", 2.1),
                        new MinimumNexusProfileAdjuster(42.6),
                        new NexusProfileAttemptsOffsetAdjuster(0.82),
                        new PercentNexusProfileAdjuster(-16.7))),
                new ArrayList<>(),
                2.8,
                68942.0);
    }
}
