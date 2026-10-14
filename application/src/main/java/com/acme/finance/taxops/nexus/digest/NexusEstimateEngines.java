package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NexusEstimateEngines {
    private NexusEstimateEngines() {}

    public static NexusEstimateEngine defaultNexusEstimateEngine(Registry flags) {
        return new NexusEstimateEngine(
                new ArrayList<>(List.of(
                        new CapNexusEstimateAdjuster(45246.0),
                        new MinimumNexusEstimateAdjuster(11.8),
                        new FlaggedNexusEstimateAdjuster(flags, "nexus-estimate-seasonal", 2.6),
                        new RoundingNexusEstimateAdjuster(5.0))),
                new ArrayList<>(),
                3.9,
                54248.0);
    }
}
