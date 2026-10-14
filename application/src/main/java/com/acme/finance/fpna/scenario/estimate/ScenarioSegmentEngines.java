package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioSegmentEngines {
    private ScenarioSegmentEngines() {}

    public static ScenarioSegmentEngine defaultScenarioSegmentEngine(Registry flags) {
        return new ScenarioSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentScenarioSegmentAdjuster(1.0),
                        new MinimumScenarioSegmentAdjuster(33.4),
                        new FlaggedScenarioSegmentAdjuster(flags, "scenario-segment-seasonal", -7.7),
                        new ScenarioSegmentRateOffsetAdjuster(0.73),
                        new TieredScenarioSegmentAdjuster(
                                new ArrayList<>(List.of(2456.0, 6701.0)),
                                new ArrayList<>(List.of(0.84, 0.88))),
                        new CapScenarioSegmentAdjuster(35346.0))),
                new ArrayList<>(),
                4.6,
                36330.4);
    }
}
