package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepSummaryEngines {
    private SweepSummaryEngines() {}

    public static SweepSummaryEngine defaultSweepSummaryEngine() {
        return new SweepSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentSweepSummaryAdjuster(22.8),
                        new NameSweepSummaryAdjuster(new HashMap<>(Map.of("north", 1.15))),
                        new SweepSummaryValueDateOffsetAdjuster(0.73))),
                new ArrayList<>(),
                3.5,
                38155.6);
    }
}
