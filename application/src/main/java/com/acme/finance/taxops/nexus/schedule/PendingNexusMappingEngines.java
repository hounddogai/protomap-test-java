package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingNexusMappingEngines {
    private PendingNexusMappingEngines() {}

    public static PendingNexusMappingEngine defaultPendingNexusMappingEngine(Registry flags) {
        return new PendingNexusMappingEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingNexusMappingAdjuster(flags, "pending-nexus-mapping-seasonal", 3.2),
                        new PendingNexusMappingApprovalLimitOffsetAdjuster(0.61),
                        new RoundingPendingNexusMappingAdjuster(0.05),
                        new RegionPendingNexusMappingAdjuster(
                                new HashMap<>(Map.of("north", 1.05, "central", 1.34, "east", 1.29))),
                        new CapPendingNexusMappingAdjuster(30808.0),
                        new PercentPendingNexusMappingAdjuster(11.1))),
                new ArrayList<>(),
                2.9,
                98317.7);
    }
}
