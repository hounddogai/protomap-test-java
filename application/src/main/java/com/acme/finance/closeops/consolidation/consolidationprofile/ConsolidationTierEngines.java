package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationTierEngines {
    private ConsolidationTierEngines() {}

    public static ConsolidationTierEngine defaultConsolidationTierEngine(Registry flags) {
        return new ConsolidationTierEngine(
                new ArrayList<>(List.of(
                        new ConsolidationTierRetriesOffsetAdjuster(0.9),
                        new FlaggedConsolidationTierAdjuster(flags, "consolidation-tier-default", 1.4),
                        new RoundingConsolidationTierAdjuster(5.0))),
                new ArrayList<>(),
                0.1,
                9157.0);
    }
}
