package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioRequestEngines {
    private ScenarioRequestEngines() {}

    public static ScenarioRequestEngine defaultScenarioRequestEngine(Registry flags) {
        return new ScenarioRequestEngine(
                new ArrayList<>(List.of(
                        new CountryScenarioRequestAdjuster(new HashMap<>(Map.of("north", 0.81, "online", 1.29, "retail", 1.1))),
                        new MinimumScenarioRequestAdjuster(38.0),
                        new CapScenarioRequestAdjuster(8227.0),
                        new FlaggedScenarioRequestAdjuster(flags, "scenario-request-global", 7.4),
                        new ScenarioRequestBookingDateOffsetAdjuster(1.43),
                        new PercentScenarioRequestAdjuster(6.5))),
                new ArrayList<>(),
                4.6,
                29032.9);
    }
}
