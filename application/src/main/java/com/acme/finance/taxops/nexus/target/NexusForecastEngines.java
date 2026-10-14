package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public final class NexusForecastEngines {
    private NexusForecastEngines() {}

    public static NexusForecastEngine defaultNexusForecastEngine() {
        return new NexusForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingNexusForecastAdjuster(1.0),
                        new TieredNexusForecastAdjuster(
                                new ArrayList<>(List.of(1646.0, 2031.0, 3425.0, 8172.0)),
                                new ArrayList<>(List.of(0.99, 1.03, 0.85, 0.83))),
                        new PercentNexusForecastAdjuster(20.3))),
                new ArrayList<>(),
                4.9,
                77948.3);
    }
}
