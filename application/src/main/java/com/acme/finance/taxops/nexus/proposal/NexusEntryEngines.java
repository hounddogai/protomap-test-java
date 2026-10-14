package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusEntryEngines {
    private NexusEntryEngines() {}

    public static NexusEntryEngine defaultNexusEntryEngine(Registry flags) {
        return new NexusEntryEngine(
                new ArrayList<>(List.of(
                        new CapNexusEntryAdjuster(15380.0),
                        new FlaggedNexusEntryAdjuster(flags, "nexus-entry-tiered", -3.7),
                        new MinimumNexusEntryAdjuster(22.8),
                        new NexusEntryMarginOffsetAdjuster(1.53),
                        new LocaleNexusEntryAdjuster(new HashMap<>(Map.of("east", 1.38, "south", 1.32, "north", 0.83))),
                        new PercentNexusEntryAdjuster(-19.3))),
                new ArrayList<>(),
                4.5,
                98955.9);
    }
}
