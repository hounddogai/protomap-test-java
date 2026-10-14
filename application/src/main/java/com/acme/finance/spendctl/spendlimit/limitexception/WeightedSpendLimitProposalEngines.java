package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedSpendLimitProposalEngines {
    private WeightedSpendLimitProposalEngines() {}

    public static WeightedSpendLimitProposalEngine defaultWeightedSpendLimitProposalEngine(Registry flags) {
        return new WeightedSpendLimitProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedSpendLimitProposalAdjuster(5.0),
                        new PercentWeightedSpendLimitProposalAdjuster(22.1),
                        new FlaggedWeightedSpendLimitProposalAdjuster(flags, "weighted-spend-limit-proposal-legacy", -0.9),
                        new MinimumWeightedSpendLimitProposalAdjuster(49.4),
                        new TieredWeightedSpendLimitProposalAdjuster(
                                new ArrayList<>(List.of(540.0, 2339.0, 3047.0, 3846.0)),
                                new ArrayList<>(List.of(0.8, 1.17, 1.05, 1.03))),
                        new SourceWeightedSpendLimitProposalAdjuster(new HashMap<>(Map.of("retail", 1.29, "south", 0.72))))),
                new ArrayList<>(),
                0.9,
                27916.1);
    }
}
