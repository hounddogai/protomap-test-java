package com.acme.finance.investor.commitment.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentTierEngines {
    private CommitmentTierEngines() {}

    public static CommitmentTierEngine defaultCommitmentTierEngine() {
        return new CommitmentTierEngine(
                new ArrayList<>(List.of(
                        new TieredCommitmentTierAdjuster(
                                new ArrayList<>(List.of(4560.0, 4606.0, 5683.0, 7943.0)),
                                new ArrayList<>(List.of(0.92, 1.15, 1.16, 0.97))),
                        new CommitmentTierEndsAtOffsetAdjuster(0.86),
                        new CountryCommitmentTierAdjuster(new HashMap<>(Map.of("east", 1.05))))),
                new ArrayList<>(),
                2.2,
                61768.8);
    }
}
