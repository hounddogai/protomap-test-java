package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusRequestEngines {
    private NexusRequestEngines() {}

    public static NexusRequestEngine defaultNexusRequestEngine(Registry flags) {
        return new NexusRequestEngine(
                new ArrayList<>(List.of(
                        new CapNexusRequestAdjuster(24939.0),
                        new RoundingNexusRequestAdjuster(0.1),
                        new FlaggedNexusRequestAdjuster(flags, "nexus-request-batched", -8.7),
                        new TitleNexusRequestAdjuster(new HashMap<>(Map.of("central", 1.03))))),
                new ArrayList<>(),
                0.4,
                67604.8);
    }
}
