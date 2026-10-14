package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusQuotaEngines {
    private NexusQuotaEngines() {}

    public static NexusQuotaEngine defaultNexusQuotaEngine(Registry flags) {
        return new NexusQuotaEngine(
                new ArrayList<>(List.of(
                        new CapNexusQuotaAdjuster(36632.0),
                        new SegmentNexusQuotaAdjuster(new HashMap<>(Map.of("online", 0.78, "retail", 1.3))),
                        new FlaggedNexusQuotaAdjuster(flags, "nexus-quota-adaptive", 7.3),
                        new TieredNexusQuotaAdjuster(
                                new ArrayList<>(List.of(4836.0, 5727.0, 6570.0, 7553.0)),
                                new ArrayList<>(List.of(1.11, 1.05, 0.8, 0.96))))),
                new ArrayList<>(),
                0.2,
                98173.7);
    }
}
