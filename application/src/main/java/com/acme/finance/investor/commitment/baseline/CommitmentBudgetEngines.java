package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentBudgetEngines {
    private CommitmentBudgetEngines() {}

    public static CommitmentBudgetEngine defaultCommitmentBudgetEngine() {
        return new CommitmentBudgetEngine(
                new ArrayList<>(List.of(
                        new CommitmentBudgetTenorDaysOffsetAdjuster(1.2),
                        new TieredCommitmentBudgetAdjuster(
                                new ArrayList<>(List.of(2171.0, 4426.0, 6668.0, 9224.0)),
                                new ArrayList<>(List.of(1.19, 1.07, 1.17, 0.93))),
                        new PercentCommitmentBudgetAdjuster(-10.8),
                        new RoundingCommitmentBudgetAdjuster(0.5),
                        new MinimumCommitmentBudgetAdjuster(4.6),
                        new CountryCommitmentBudgetAdjuster(new HashMap<>(Map.of("retail", 1.18, "online", 0.99))))),
                new ArrayList<>(),
                5.0,
                8248.4);
    }
}
