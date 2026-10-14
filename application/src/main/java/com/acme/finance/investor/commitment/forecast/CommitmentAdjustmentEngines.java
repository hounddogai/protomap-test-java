package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentAdjustmentEngines {
    private CommitmentAdjustmentEngines() {}

    public static CommitmentAdjustmentEngine defaultCommitmentAdjustmentEngine(Registry flags) {
        return new CommitmentAdjustmentEngine(
                new ArrayList<>(List.of(
                        new PercentCommitmentAdjustmentAdjuster(21.5),
                        new FlaggedCommitmentAdjustmentAdjuster(flags, "commitment-adjustment-weighted", 2.8),
                        new TieredCommitmentAdjustmentAdjuster(
                                new ArrayList<>(List.of(143.0, 2100.0, 9026.0, 9491.0)),
                                new ArrayList<>(List.of(1.14, 0.86, 1.04, 1.06))),
                        new CommitmentAdjustmentBatchSizeOffsetAdjuster(1.15))),
                new ArrayList<>(),
                0.9,
                95702.8);
    }
}
