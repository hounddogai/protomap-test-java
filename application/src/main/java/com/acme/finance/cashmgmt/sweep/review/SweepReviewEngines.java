package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepReviewEngines {
    private SweepReviewEngines() {}

    public static SweepReviewEngine defaultSweepReviewEngine() {
        return new SweepReviewEngine(
                new ArrayList<>(List.of(
                        new PercentSweepReviewAdjuster(9.9),
                        new CapSweepReviewAdjuster(8426.0),
                        new TieredSweepReviewAdjuster(
                                new ArrayList<>(List.of(3433.0, 3695.0, 8788.0)),
                                new ArrayList<>(List.of(1.1, 1.03, 0.97))),
                        new SweepReviewFloorValueOffsetAdjuster(1.18),
                        new SourceSweepReviewAdjuster(new HashMap<>(Map.of("east", 0.78, "north", 1.34))),
                        new RoundingSweepReviewAdjuster(0.1))),
                new ArrayList<>(),
                0.3,
                61701.3);
    }
}
