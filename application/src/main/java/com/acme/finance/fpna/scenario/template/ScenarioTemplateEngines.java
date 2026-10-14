package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioTemplateEngines {
    private ScenarioTemplateEngines() {}

    public static ScenarioTemplateEngine defaultScenarioTemplateEngine(Registry flags) {
        return new ScenarioTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredScenarioTemplateAdjuster(
                                new ArrayList<>(List.of(4892.0, 4909.0, 9358.0)),
                                new ArrayList<>(List.of(1.07, 0.9, 1.18))),
                        new FlaggedScenarioTemplateAdjuster(flags, "scenario-template-seasonal", 9.0),
                        new PercentScenarioTemplateAdjuster(24.1))),
                new ArrayList<>(),
                2.2,
                58154.6);
    }
}
