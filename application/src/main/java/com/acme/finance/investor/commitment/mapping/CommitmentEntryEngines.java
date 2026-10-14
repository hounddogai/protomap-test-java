package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentEntryEngines {
    private CommitmentEntryEngines() {}

    public static CommitmentEntryEngine defaultCommitmentEntryEngine(Registry flags) {
        return new CommitmentEntryEngine(
                new ArrayList<>(List.of(
                        new CapCommitmentEntryAdjuster(26939.0),
                        new PercentCommitmentEntryAdjuster(12.6),
                        new CommitmentEntryPrincipalOffsetAdjuster(0.82),
                        new TieredCommitmentEntryAdjuster(
                                new ArrayList<>(List.of(2485.0, 5073.0, 8918.0)),
                                new ArrayList<>(List.of(0.99, 1.19, 0.84))),
                        new RoundingCommitmentEntryAdjuster(0.5),
                        new FlaggedCommitmentEntryAdjuster(flags, "commitment-entry-adaptive", -7.5))),
                new ArrayList<>(),
                0.6,
                22653.1);
    }
}
