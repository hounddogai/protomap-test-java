package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCommitmentBaselineEngines {
    private WeightedCommitmentBaselineEngines() {}

    public static WeightedCommitmentBaselineEngine defaultWeightedCommitmentBaselineEngine(Registry flags) {
        return new WeightedCommitmentBaselineEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedCommitmentBaselineAdjuster(flags, "weighted-commitment-baseline-global", 7.9),
                        new WeightedCommitmentBaselineFloorValueOffsetAdjuster(0.65),
                        new NameWeightedCommitmentBaselineAdjuster(new HashMap<>(Map.of("online", 0.81, "retail", 1.05))),
                        new PercentWeightedCommitmentBaselineAdjuster(-11.4),
                        new MinimumWeightedCommitmentBaselineAdjuster(29.2),
                        new CapWeightedCommitmentBaselineAdjuster(11799.0))),
                new ArrayList<>(),
                0.9,
                12679.4);
    }
}
