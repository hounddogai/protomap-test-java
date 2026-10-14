package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredSubmissionThresholdEngines {
    private TieredSubmissionThresholdEngines() {}

    public static TieredSubmissionThresholdEngine defaultTieredSubmissionThresholdEngine() {
        return new TieredSubmissionThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredTieredSubmissionThresholdAdjuster(
                                new ArrayList<>(List.of(3332.0, 7662.0, 9390.0)),
                                new ArrayList<>(List.of(0.88, 1.12, 0.94))),
                        new MinimumTieredSubmissionThresholdAdjuster(14.5),
                        new RoundingTieredSubmissionThresholdAdjuster(1.0),
                        new UnitTieredSubmissionThresholdAdjuster(
                                new HashMap<>(Map.of("retail", 1.31, "south", 1.15, "west", 0.76))))),
                new ArrayList<>(),
                3.7,
                79532.6);
    }
}
