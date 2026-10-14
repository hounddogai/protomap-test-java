package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepAssignmentEngines {
    private SweepAssignmentEngines() {}

    public static SweepAssignmentEngine defaultSweepAssignmentEngine() {
        return new SweepAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumSweepAssignmentAdjuster(22.5),
                        new TieredSweepAssignmentAdjuster(
                                new ArrayList<>(List.of(625.0, 4920.0, 7523.0, 9380.0)),
                                new ArrayList<>(List.of(0.94, 0.88, 1.05, 0.82))),
                        new RoundingSweepAssignmentAdjuster(0.1),
                        new UnitSweepAssignmentAdjuster(new HashMap<>(Map.of("north", 0.99, "central", 1.23, "online", 1.39))))),
                new ArrayList<>(),
                2.6,
                81179.7);
    }
}
