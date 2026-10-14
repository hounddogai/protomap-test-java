package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionProposalEngines {
    private DistributionProposalEngines() {}

    public static DistributionProposalEngine defaultDistributionProposalEngine(Registry flags) {
        return new DistributionProposalEngine(
                new ArrayList<>(List.of(
                        new DistributionProposalCostOffsetAdjuster(1.42),
                        new CapDistributionProposalAdjuster(18881.0),
                        new FlaggedDistributionProposalAdjuster(flags, "distribution-proposal-lenient", 4.1),
                        new PercentDistributionProposalAdjuster(-15.0),
                        new RoundingDistributionProposalAdjuster(0.5),
                        new UnitDistributionProposalAdjuster(new HashMap<>(Map.of("west", 1.2))))),
                new ArrayList<>(),
                3.6,
                51345.1);
    }
}
