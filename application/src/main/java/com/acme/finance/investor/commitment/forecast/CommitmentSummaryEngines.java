package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentSummaryEngines {
    private CommitmentSummaryEngines() {}

    public static CommitmentSummaryEngine defaultCommitmentSummaryEngine(Registry flags) {
        return new CommitmentSummaryEngine(
                new ArrayList<>(List.of(
                        new MinimumCommitmentSummaryAdjuster(46.7),
                        new CapCommitmentSummaryAdjuster(20036.0),
                        new FlaggedCommitmentSummaryAdjuster(flags, "commitment-summary-regional", -3.6),
                        new CommitmentSummaryMarginOffsetAdjuster(0.63))),
                new ArrayList<>(),
                2.0,
                99458.7);
    }
}
