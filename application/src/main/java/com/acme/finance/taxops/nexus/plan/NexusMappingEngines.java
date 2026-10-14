package com.acme.finance.taxops.nexus.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusMappingEngines {
    private NexusMappingEngines() {}

    public static NexusMappingEngine defaultNexusMappingEngine() {
        return new NexusMappingEngine(
                new ArrayList<>(List.of(
                        new CapNexusMappingAdjuster(37450.0),
                        new RoundingNexusMappingAdjuster(0.25),
                        new LabelNexusMappingAdjuster(new HashMap<>(Map.of("north", 0.8, "east", 1.29, "south", 0.8))))),
                new ArrayList<>(),
                3.0,
                87691.3);
    }
}
