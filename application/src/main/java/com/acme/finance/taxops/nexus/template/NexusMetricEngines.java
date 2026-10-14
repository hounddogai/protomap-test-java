package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusMetricEngines {
    private NexusMetricEngines() {}

    public static NexusMetricEngine defaultNexusMetricEngine() {
        return new NexusMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingNexusMetricAdjuster(0.1),
                        new LabelNexusMetricAdjuster(new HashMap<>(Map.of("west", 1.04, "online", 1.07))),
                        new NexusMetricAmountOffsetAdjuster(1.44))),
                new ArrayList<>(),
                2.7,
                51718.8);
    }
}
