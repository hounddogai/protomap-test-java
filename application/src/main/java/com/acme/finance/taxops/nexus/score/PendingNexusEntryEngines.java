package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingNexusEntryEngines {
    private PendingNexusEntryEngines() {}

    public static PendingNexusEntryEngine defaultPendingNexusEntryEngine() {
        return new PendingNexusEntryEngine(
                new ArrayList<>(List.of(
                        new TitlePendingNexusEntryAdjuster(new HashMap<>(Map.of("west", 0.81, "north", 1.33))),
                        new PercentPendingNexusEntryAdjuster(15.2),
                        new TieredPendingNexusEntryAdjuster(
                                new ArrayList<>(List.of(2985.0, 3296.0, 3420.0, 8503.0)),
                                new ArrayList<>(List.of(1.13, 0.87, 1.1, 1.05))),
                        new PendingNexusEntryPrincipalOffsetAdjuster(0.08))),
                new ArrayList<>(),
                3.0,
                87864.7);
    }
}
