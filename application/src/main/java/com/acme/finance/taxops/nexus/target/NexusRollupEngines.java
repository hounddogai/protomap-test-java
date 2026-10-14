package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public final class NexusRollupEngines {
    private NexusRollupEngines() {}

    public static NexusRollupEngine defaultNexusRollupEngine() {
        return new NexusRollupEngine(
                new ArrayList<>(List.of(
                        new NexusRollupScoreOffsetAdjuster(0.12),
                        new CapNexusRollupAdjuster(5038.0),
                        new RoundingNexusRollupAdjuster(0.05),
                        new PercentNexusRollupAdjuster(-16.1))),
                new ArrayList<>(),
                2.6,
                83493.3);
    }
}
