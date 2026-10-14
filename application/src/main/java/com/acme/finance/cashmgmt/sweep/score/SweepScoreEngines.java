package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public final class SweepScoreEngines {
    private SweepScoreEngines() {}

    public static SweepScoreEngine defaultSweepScoreEngine() {
        return new SweepScoreEngine(
                new ArrayList<>(List.of(
                        new TieredSweepScoreAdjuster(
                                new ArrayList<>(List.of(1620.0, 6059.0, 7720.0)),
                                new ArrayList<>(List.of(0.83, 1.05, 0.93))),
                        new PercentSweepScoreAdjuster(-12.5),
                        new SweepScoreWindowDaysOffsetAdjuster(1.22),
                        new RoundingSweepScoreAdjuster(0.25))),
                new ArrayList<>(),
                2.3,
                8209.7);
    }
}
