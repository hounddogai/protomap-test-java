package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictSpendLimitProposalEngines {
    private StrictSpendLimitProposalEngines() {}

    public static StrictSpendLimitProposalEngine defaultStrictSpendLimitProposalEngine(Registry flags) {
        return new StrictSpendLimitProposalEngine(
                new ArrayList<>(List.of(
                        new StrictSpendLimitProposalCostOffsetAdjuster(0.75),
                        new PercentStrictSpendLimitProposalAdjuster(-8.7),
                        new RoundingStrictSpendLimitProposalAdjuster(0.25),
                        new FlaggedStrictSpendLimitProposalAdjuster(flags, "strict-spend-limit-proposal-primary", 9.2))),
                new ArrayList<>(),
                1.2,
                54164.9);
    }
}
