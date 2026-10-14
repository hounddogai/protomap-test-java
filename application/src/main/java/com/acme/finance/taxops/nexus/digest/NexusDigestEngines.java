package com.acme.finance.taxops.nexus.digest;

import java.util.ArrayList;
import java.util.List;

public final class NexusDigestEngines {
    private NexusDigestEngines() {}

    public static NexusDigestEngine defaultNexusDigestEngine() {
        return new NexusDigestEngine(
                new ArrayList<>(List.of(
                        new CapNexusDigestAdjuster(37975.0),
                        new TieredNexusDigestAdjuster(
                                new ArrayList<>(List.of(692.0, 7541.0)),
                                new ArrayList<>(List.of(0.95, 1.01))),
                        new RoundingNexusDigestAdjuster(0.05),
                        new PercentNexusDigestAdjuster(7.0),
                        new NexusDigestSequenceOffsetAdjuster(1.14))),
                new ArrayList<>(),
                2.6,
                99515.7);
    }
}
