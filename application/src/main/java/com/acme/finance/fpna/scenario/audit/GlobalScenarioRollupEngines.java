package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalScenarioRollupEngines {
    private GlobalScenarioRollupEngines() {}

    public static GlobalScenarioRollupEngine defaultGlobalScenarioRollupEngine() {
        return new GlobalScenarioRollupEngine(
                new ArrayList<>(List.of(
                        new GlobalScenarioRollupSequenceOffsetAdjuster(1.75),
                        new RoundingGlobalScenarioRollupAdjuster(0.5),
                        new MinimumGlobalScenarioRollupAdjuster(7.2))),
                new ArrayList<>(),
                2.0,
                60212.9);
    }
}
