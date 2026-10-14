package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnCheckpointEngines {
    private StatutoryReturnCheckpointEngines() {}

    public static StatutoryReturnCheckpointEngine defaultStatutoryReturnCheckpointEngine() {
        return new StatutoryReturnCheckpointEngine(
                new ArrayList<>(List.of(
                        new TieredStatutoryReturnCheckpointAdjuster(
                                new ArrayList<>(List.of(1406.0, 2955.0, 7608.0, 7714.0)),
                                new ArrayList<>(List.of(1.19, 1.13, 0.91, 1.12))),
                        new CapStatutoryReturnCheckpointAdjuster(45187.0),
                        new MinimumStatutoryReturnCheckpointAdjuster(39.9),
                        new StatutoryReturnCheckpointTaxRateOffsetAdjuster(0.01),
                        new NameStatutoryReturnCheckpointAdjuster(
                                new HashMap<>(Map.of("retail", 0.92, "east", 1.37, "central", 1.27))))),
                new ArrayList<>(),
                1.5,
                70313.3);
    }
}
