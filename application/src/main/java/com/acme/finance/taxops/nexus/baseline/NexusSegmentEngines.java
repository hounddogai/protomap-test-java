package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NexusSegmentEngines {
    private NexusSegmentEngines() {}

    public static NexusSegmentEngine defaultNexusSegmentEngine(Registry flags) {
        return new NexusSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentNexusSegmentAdjuster(17.9),
                        new RoundingNexusSegmentAdjuster(0.05),
                        new FlaggedNexusSegmentAdjuster(flags, "nexus-segment-batched", 0.3))),
                new ArrayList<>(),
                2.8,
                84594.0);
    }
}
