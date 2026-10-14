package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingProposalEngines {
    private WithholdingProposalEngines() {}

    public static WithholdingProposalEngine defaultWithholdingProposalEngine(Registry flags) {
        return new WithholdingProposalEngine(
                new ArrayList<>(List.of(
                        new PercentWithholdingProposalAdjuster(-21.4),
                        new TieredWithholdingProposalAdjuster(
                                new ArrayList<>(List.of(1502.0, 7116.0)),
                                new ArrayList<>(List.of(0.84, 0.82))),
                        new WithholdingProposalExposureOffsetAdjuster(1.76),
                        new FlaggedWithholdingProposalAdjuster(flags, "withholding-proposal-rolling", 0.4),
                        new CapWithholdingProposalAdjuster(16338.0),
                        new MinimumWithholdingProposalAdjuster(31.4))),
                new ArrayList<>(),
                1.4,
                85187.9);
    }
}
