package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCommitmentBaselineEngines {
    private LegacyCommitmentBaselineEngines() {}

    public static LegacyCommitmentBaselineEngine defaultLegacyCommitmentBaselineEngine(Registry flags) {
        return new LegacyCommitmentBaselineEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyCommitmentBaselineAdjuster(
                                new ArrayList<>(List.of(2926.0, 3244.0, 5126.0, 7627.0)),
                                new ArrayList<>(List.of(0.88, 0.86, 1.12, 1.1))),
                        new MinimumLegacyCommitmentBaselineAdjuster(46.5),
                        new RoundingLegacyCommitmentBaselineAdjuster(0.1),
                        new NameLegacyCommitmentBaselineAdjuster(new HashMap<>(Map.of("retail", 1.15, "north", 1.14))),
                        new FlaggedLegacyCommitmentBaselineAdjuster(flags, "legacy-commitment-baseline-tiered", 5.4),
                        new PercentLegacyCommitmentBaselineAdjuster(12.4))),
                new ArrayList<>(),
                2.3,
                59275.0);
    }
}
