package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentAllocationEngines {
    private CommitmentAllocationEngines() {}

    public static CommitmentAllocationEngine defaultCommitmentAllocationEngine() {
        return new CommitmentAllocationEngine(
                new ArrayList<>(List.of(
                        new CommitmentAllocationTaxRateOffsetAdjuster(1.84),
                        new PercentCommitmentAllocationAdjuster(-9.3),
                        new MinimumCommitmentAllocationAdjuster(7.8),
                        new LabelCommitmentAllocationAdjuster(
                                new HashMap<>(Map.of("west", 1.22, "south", 1.01, "central", 0.86))))),
                new ArrayList<>(),
                3.8,
                48081.4);
    }
}
