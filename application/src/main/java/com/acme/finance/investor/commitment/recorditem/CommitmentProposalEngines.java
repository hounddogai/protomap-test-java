package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentProposalEngines {
    private CommitmentProposalEngines() {}

    public static CommitmentProposalEngine defaultCommitmentProposalEngine(Registry flags) {
        return new CommitmentProposalEngine(
                new ArrayList<>(List.of(
                        new TitleCommitmentProposalAdjuster(new HashMap<>(Map.of("retail", 1.25))),
                        new FlaggedCommitmentProposalAdjuster(flags, "commitment-proposal-lenient", 6.2),
                        new RoundingCommitmentProposalAdjuster(1.0))),
                new ArrayList<>(),
                2.3,
                58260.2);
    }
}
