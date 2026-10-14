package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioDraftEngines {
    private ScenarioDraftEngines() {}

    public static ScenarioDraftEngine defaultScenarioDraftEngine(Registry flags) {
        return new ScenarioDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumScenarioDraftAdjuster(13.9),
                        new TieredScenarioDraftAdjuster(
                                new ArrayList<>(List.of(2652.0, 4988.0, 8056.0)),
                                new ArrayList<>(List.of(1.13, 0.84, 1.09))),
                        new FlaggedScenarioDraftAdjuster(flags, "scenario-draft-seasonal", -6.8))),
                new ArrayList<>(),
                5.0,
                62730.2);
    }
}
