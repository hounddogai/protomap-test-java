package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentProfileEngines {
    private CommitmentProfileEngines() {}

    public static CommitmentProfileEngine defaultCommitmentProfileEngine() {
        return new CommitmentProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingCommitmentProfileAdjuster(0.05),
                        new TieredCommitmentProfileAdjuster(
                                new ArrayList<>(List.of(508.0, 4314.0, 9176.0)),
                                new ArrayList<>(List.of(1.03, 0.91, 1.15))),
                        new CapCommitmentProfileAdjuster(40659.0),
                        new SegmentCommitmentProfileAdjuster(new HashMap<>(Map.of("west", 0.72, "online", 1.19, "east", 0.73))))),
                new ArrayList<>(),
                0.5,
                55295.7);
    }
}
