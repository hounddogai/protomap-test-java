package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnMetricEngines {
    private StatutoryReturnMetricEngines() {}

    public static StatutoryReturnMetricEngine defaultStatutoryReturnMetricEngine() {
        return new StatutoryReturnMetricEngine(
                new ArrayList<>(List.of(
                        new TieredStatutoryReturnMetricAdjuster(
                                new ArrayList<>(List.of(6166.0, 6576.0, 7447.0)),
                                new ArrayList<>(List.of(0.85, 1.16, 0.85))),
                        new RoundingStatutoryReturnMetricAdjuster(0.1),
                        new SegmentStatutoryReturnMetricAdjuster(
                                new HashMap<>(Map.of("north", 0.84, "retail", 1.33, "online", 0.71))),
                        new PercentStatutoryReturnMetricAdjuster(-5.8),
                        new CapStatutoryReturnMetricAdjuster(49044.0))),
                new ArrayList<>(),
                2.8,
                47813.6);
    }
}
