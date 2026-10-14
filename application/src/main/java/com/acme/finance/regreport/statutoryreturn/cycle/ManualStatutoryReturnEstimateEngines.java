package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualStatutoryReturnEstimateEngines {
    private ManualStatutoryReturnEstimateEngines() {}

    public static ManualStatutoryReturnEstimateEngine defaultManualStatutoryReturnEstimateEngine() {
        return new ManualStatutoryReturnEstimateEngine(
                new ArrayList<>(List.of(
                        new CategoryManualStatutoryReturnEstimateAdjuster(new HashMap<>(Map.of("south", 1.08, "online", 1.0))),
                        new TieredManualStatutoryReturnEstimateAdjuster(
                                new ArrayList<>(List.of(1940.0, 3617.0, 5985.0)),
                                new ArrayList<>(List.of(1.18, 1.14, 0.86))),
                        new CapManualStatutoryReturnEstimateAdjuster(30131.0),
                        new ManualStatutoryReturnEstimateRateOffsetAdjuster(1.01),
                        new RoundingManualStatutoryReturnEstimateAdjuster(0.05))),
                new ArrayList<>(),
                2.8,
                93296.1);
    }
}
