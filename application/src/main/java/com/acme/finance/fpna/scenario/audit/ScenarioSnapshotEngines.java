package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioSnapshotEngines {
    private ScenarioSnapshotEngines() {}

    public static ScenarioSnapshotEngine defaultScenarioSnapshotEngine() {
        return new ScenarioSnapshotEngine(
                new ArrayList<>(List.of(
                        new UnitScenarioSnapshotAdjuster(new HashMap<>(Map.of("online", 0.98, "retail", 1.26))),
                        new TieredScenarioSnapshotAdjuster(
                                new ArrayList<>(List.of(2649.0, 9861.0)),
                                new ArrayList<>(List.of(0.98, 0.81))),
                        new CapScenarioSnapshotAdjuster(6103.0))),
                new ArrayList<>(),
                4.8,
                23430.5);
    }
}
