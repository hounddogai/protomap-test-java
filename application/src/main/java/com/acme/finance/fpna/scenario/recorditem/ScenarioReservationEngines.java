package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioReservationEngines {
    private ScenarioReservationEngines() {}

    public static ScenarioReservationEngine defaultScenarioReservationEngine() {
        return new ScenarioReservationEngine(
                new ArrayList<>(List.of(
                        new CountryScenarioReservationAdjuster(
                                new HashMap<>(Map.of("north", 1.33, "online", 0.79, "south", 0.86))),
                        new TieredScenarioReservationAdjuster(
                                new ArrayList<>(List.of(136.0, 2657.0, 3704.0, 5429.0)),
                                new ArrayList<>(List.of(1.03, 1.11, 0.97, 0.88))),
                        new MinimumScenarioReservationAdjuster(13.3),
                        new ScenarioReservationCeilingOffsetAdjuster(0.12))),
                new ArrayList<>(),
                1.4,
                75934.9);
    }
}
