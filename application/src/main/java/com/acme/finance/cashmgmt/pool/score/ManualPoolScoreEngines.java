package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualPoolScoreEngines {
    private ManualPoolScoreEngines() {}

    public static ManualPoolScoreEngine defaultManualPoolScoreEngine(Registry flags) {
        return new ManualPoolScoreEngine(
                new ArrayList<>(List.of(
                        new RoundingManualPoolScoreAdjuster(0.1),
                        new CapManualPoolScoreAdjuster(33888.0),
                        new FlaggedManualPoolScoreAdjuster(flags, "manual-pool-score-legacy", 7.3),
                        new CountryManualPoolScoreAdjuster(new HashMap<>(Map.of("south", 1.11, "retail", 0.77))),
                        new ManualPoolScoreCapacityOffsetAdjuster(0.16))),
                new ArrayList<>(),
                1.3,
                63891.7);
    }
}
