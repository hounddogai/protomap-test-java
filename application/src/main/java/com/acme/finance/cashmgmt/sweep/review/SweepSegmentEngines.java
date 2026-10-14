package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepSegmentEngines {
    private SweepSegmentEngines() {}

    public static SweepSegmentEngine defaultSweepSegmentEngine() {
        return new SweepSegmentEngine(
                new ArrayList<>(List.of(
                        new SourceSweepSegmentAdjuster(new HashMap<>(Map.of("east", 0.97, "south", 0.88))),
                        new RoundingSweepSegmentAdjuster(5.0),
                        new SweepSegmentRevisionOffsetAdjuster(0.5),
                        new MinimumSweepSegmentAdjuster(7.4))),
                new ArrayList<>(),
                1.4,
                7278.5);
    }
}
