package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationProposalEngines {
    private ConsolidationProposalEngines() {}

    public static ConsolidationProposalEngine defaultConsolidationProposalEngine(Registry flags) {
        return new ConsolidationProposalEngine(
                new ArrayList<>(List.of(
                        new FlaggedConsolidationProposalAdjuster(flags, "consolidation-proposal-batched", -8.7),
                        new MinimumConsolidationProposalAdjuster(20.0),
                        new CountryConsolidationProposalAdjuster(new HashMap<>(Map.of("north", 1.04, "retail", 0.71))),
                        new PercentConsolidationProposalAdjuster(13.3),
                        new ConsolidationProposalUpdatedAtOffsetAdjuster(1.27),
                        new CapConsolidationProposalAdjuster(18083.0))),
                new ArrayList<>(),
                4.9,
                4548.4);
    }
}
