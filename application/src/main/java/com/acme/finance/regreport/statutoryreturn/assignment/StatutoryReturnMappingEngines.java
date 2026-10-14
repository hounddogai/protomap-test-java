package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnMappingEngines {
    private StatutoryReturnMappingEngines() {}

    public static StatutoryReturnMappingEngine defaultStatutoryReturnMappingEngine() {
        return new StatutoryReturnMappingEngine(
                new ArrayList<>(List.of(
                        new PercentStatutoryReturnMappingAdjuster(0.5),
                        new StatutoryReturnMappingRateOffsetAdjuster(0.33),
                        new LabelStatutoryReturnMappingAdjuster(new HashMap<>(Map.of("central", 1.27))))),
                new ArrayList<>(),
                0.3,
                23700.7);
    }
}
