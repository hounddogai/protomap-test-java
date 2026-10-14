package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepProfileEngines {
    private SweepProfileEngines() {}

    public static SweepProfileEngine defaultSweepProfileEngine() {
        return new SweepProfileEngine(
                new ArrayList<>(List.of(
                        new CapSweepProfileAdjuster(11406.0),
                        new TieredSweepProfileAdjuster(
                                new ArrayList<>(List.of(2087.0, 5517.0, 8572.0)),
                                new ArrayList<>(List.of(1.13, 0.84, 1.07))),
                        new MinimumSweepProfileAdjuster(36.0),
                        new PercentSweepProfileAdjuster(-23.6),
                        new LabelSweepProfileAdjuster(new HashMap<>(Map.of("south", 1.26))))),
                new ArrayList<>(),
                3.4,
                35975.5);
    }
}
