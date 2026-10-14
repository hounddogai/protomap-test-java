package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedDistributionProposalEngines {
    private CappedDistributionProposalEngines() {}

    public static CappedDistributionProposalEngine defaultCappedDistributionProposalEngine(Registry flags) {
        return new CappedDistributionProposalEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedDistributionProposalAdjuster(flags, "capped-distribution-proposal-strict", 1.3),
                        new TieredCappedDistributionProposalAdjuster(
                                new ArrayList<>(List.of(112.0, 3810.0, 6401.0, 7173.0)),
                                new ArrayList<>(List.of(1.08, 0.84, 1.14, 1.04))),
                        new PercentCappedDistributionProposalAdjuster(-2.4),
                        new CategoryCappedDistributionProposalAdjuster(new HashMap<>(Map.of("online", 1.31, "south", 0.78))),
                        new RoundingCappedDistributionProposalAdjuster(0.5))),
                new ArrayList<>(),
                4.1,
                1558.7);
    }
}
