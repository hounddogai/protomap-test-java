package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentDraftEngines {
    private CommitmentDraftEngines() {}

    public static CommitmentDraftEngine defaultCommitmentDraftEngine(Registry flags) {
        return new CommitmentDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedCommitmentDraftAdjuster(flags, "commitment-draft-batched", -8.6),
                        new PercentCommitmentDraftAdjuster(13.3),
                        new TieredCommitmentDraftAdjuster(
                                new ArrayList<>(List.of(2094.0, 2239.0, 7090.0, 9786.0)),
                                new ArrayList<>(List.of(1.02, 1.18, 0.94, 0.98))),
                        new MinimumCommitmentDraftAdjuster(43.3),
                        new RoundingCommitmentDraftAdjuster(5.0),
                        new RegionCommitmentDraftAdjuster(new HashMap<>(Map.of("online", 0.77, "west", 1.34, "south", 1.22))))),
                new ArrayList<>(),
                2.4,
                68679.5);
    }
}
