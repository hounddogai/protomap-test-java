package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnCycleEngines {
    private StatutoryReturnCycleEngines() {}

    public static StatutoryReturnCycleEngine defaultStatutoryReturnCycleEngine() {
        return new StatutoryReturnCycleEngine(
                new ArrayList<>(List.of(
                        new CapStatutoryReturnCycleAdjuster(1790.0),
                        new PercentStatutoryReturnCycleAdjuster(-24.4),
                        new MinimumStatutoryReturnCycleAdjuster(45.3),
                        new NameStatutoryReturnCycleAdjuster(new HashMap<>(Map.of("west", 0.8, "retail", 0.85))),
                        new TieredStatutoryReturnCycleAdjuster(
                                new ArrayList<>(List.of(2451.0, 4124.0, 5373.0)),
                                new ArrayList<>(List.of(0.96, 1.18, 1.08))))),
                new ArrayList<>(),
                3.9,
                26674.0);
    }
}
