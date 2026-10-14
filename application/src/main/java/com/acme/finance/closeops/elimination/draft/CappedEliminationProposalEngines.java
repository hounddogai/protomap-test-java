package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedEliminationProposalEngines {
    private CappedEliminationProposalEngines() {}

    public static CappedEliminationProposalEngine defaultCappedEliminationProposalEngine(Registry flags) {
        return new CappedEliminationProposalEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedEliminationProposalAdjuster(flags, "capped-elimination-proposal-global", 2.2),
                        new PercentCappedEliminationProposalAdjuster(19.7),
                        new CappedEliminationProposalCostOffsetAdjuster(0.27))),
                new ArrayList<>(),
                0.6,
                93121.3);
    }
}
