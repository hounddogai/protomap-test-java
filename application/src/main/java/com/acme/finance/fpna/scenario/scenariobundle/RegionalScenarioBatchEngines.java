package com.acme.finance.fpna.scenario.scenariobundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalScenarioBatchEngines {
    private RegionalScenarioBatchEngines() {}

    public static RegionalScenarioBatchEngine defaultRegionalScenarioBatchEngine() {
        return new RegionalScenarioBatchEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalScenarioBatchAdjuster(3.3),
                        new TieredRegionalScenarioBatchAdjuster(
                                new ArrayList<>(List.of(1276.0, 3262.0, 3375.0)),
                                new ArrayList<>(List.of(1.15, 0.97, 1.16))),
                        new ChannelRegionalScenarioBatchAdjuster(
                                new HashMap<>(Map.of("online", 1.03, "east", 1.35, "west", 0.74))))),
                new ArrayList<>(),
                1.5,
                40799.7);
    }
}
