package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentCycleEngines {
    private CommitmentCycleEngines() {}

    public static CommitmentCycleEngine defaultCommitmentCycleEngine(Registry flags) {
        return new CommitmentCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingCommitmentCycleAdjuster(0.05),
                        new TieredCommitmentCycleAdjuster(
                                new ArrayList<>(List.of(1606.0, 7621.0)),
                                new ArrayList<>(List.of(1.11, 1.05))),
                        new FlaggedCommitmentCycleAdjuster(flags, "commitment-cycle-global", -5.0),
                        new CommitmentCycleFloorValueOffsetAdjuster(1.7))),
                new ArrayList<>(),
                1.0,
                2705.6);
    }
}
