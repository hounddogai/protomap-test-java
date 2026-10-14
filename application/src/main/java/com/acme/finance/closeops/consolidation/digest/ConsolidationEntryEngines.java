package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationEntryEngines {
    private ConsolidationEntryEngines() {}

    public static ConsolidationEntryEngine defaultConsolidationEntryEngine(Registry flags) {
        return new ConsolidationEntryEngine(
                new ArrayList<>(List.of(
                        new TieredConsolidationEntryAdjuster(
                                new ArrayList<>(List.of(92.0, 8788.0)),
                                new ArrayList<>(List.of(1.19, 0.87))),
                        new FlaggedConsolidationEntryAdjuster(flags, "consolidation-entry-weighted", 9.2),
                        new ConsolidationEntryThresholdOffsetAdjuster(1.07),
                        new TitleConsolidationEntryAdjuster(new HashMap<>(Map.of("east", 1.27, "west", 1.04, "north", 0.95))))),
                new ArrayList<>(),
                4.3,
                21664.2);
    }
}
