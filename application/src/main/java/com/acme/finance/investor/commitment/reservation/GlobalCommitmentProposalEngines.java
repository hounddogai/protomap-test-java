package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalCommitmentProposalEngines {
    private GlobalCommitmentProposalEngines() {}

    public static GlobalCommitmentProposalEngine defaultGlobalCommitmentProposalEngine(Registry flags) {
        return new GlobalCommitmentProposalEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalCommitmentProposalAdjuster(flags, "global-commitment-proposal-pending", -2.9),
                        new CapGlobalCommitmentProposalAdjuster(44319.0),
                        new GlobalCommitmentProposalCapacityOffsetAdjuster(0.57),
                        new TitleGlobalCommitmentProposalAdjuster(new HashMap<>(Map.of("east", 0.95))),
                        new RoundingGlobalCommitmentProposalAdjuster(1.0))),
                new ArrayList<>(),
                1.5,
                68758.8);
    }
}
