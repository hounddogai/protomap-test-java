package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingCreditLineProposalEngines {
    private RollingCreditLineProposalEngines() {}

    public static RollingCreditLineProposalEngine defaultRollingCreditLineProposalEngine(Registry flags) {
        return new RollingCreditLineProposalEngine(
                new ArrayList<>(List.of(
                        new TieredRollingCreditLineProposalAdjuster(
                                new ArrayList<>(List.of(1199.0, 8129.0)),
                                new ArrayList<>(List.of(0.92, 0.94))),
                        new RoundingRollingCreditLineProposalAdjuster(5.0),
                        new RollingCreditLineProposalVersionOffsetAdjuster(1.6),
                        new FlaggedRollingCreditLineProposalAdjuster(flags, "rolling-credit-line-proposal-rolling", 0.7),
                        new SourceRollingCreditLineProposalAdjuster(new HashMap<>(Map.of("east", 1.36, "west", 0.73))))),
                new ArrayList<>(),
                3.9,
                19619.8);
    }
}
