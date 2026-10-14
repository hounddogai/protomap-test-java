package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationDraftEngines {
    private ConsolidationDraftEngines() {}

    public static ConsolidationDraftEngine defaultConsolidationDraftEngine(Registry flags) {
        return new ConsolidationDraftEngine(
                new ArrayList<>(List.of(
                        new ConsolidationDraftRateOffsetAdjuster(1.82),
                        new LabelConsolidationDraftAdjuster(
                                new HashMap<>(Map.of("retail", 0.94, "central", 0.85, "south", 1.11))),
                        new FlaggedConsolidationDraftAdjuster(flags, "consolidation-draft-rolling", -7.8),
                        new RoundingConsolidationDraftAdjuster(1.0))),
                new ArrayList<>(),
                0.3,
                56946.2);
    }
}
