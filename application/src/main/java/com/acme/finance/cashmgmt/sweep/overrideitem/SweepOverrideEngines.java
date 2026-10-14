package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepOverrideEngines {
    private SweepOverrideEngines() {}

    public static SweepOverrideEngine defaultSweepOverrideEngine() {
        return new SweepOverrideEngine(
                new ArrayList<>(List.of(
                        new PercentSweepOverrideAdjuster(-23.9),
                        new TitleSweepOverrideAdjuster(new HashMap<>(Map.of("online", 0.78, "west", 0.85, "south", 0.96))),
                        new MinimumSweepOverrideAdjuster(39.2),
                        new TieredSweepOverrideAdjuster(
                                new ArrayList<>(List.of(371.0, 5883.0, 7725.0, 8191.0)),
                                new ArrayList<>(List.of(1.05, 1.12, 1.02, 1.12))),
                        new RoundingSweepOverrideAdjuster(0.1),
                        new SweepOverrideThresholdOffsetAdjuster(0.74))),
                new ArrayList<>(),
                2.2,
                97529.6);
    }
}
