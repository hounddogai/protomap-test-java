package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnEstimateEngines {
    private StatutoryReturnEstimateEngines() {}

    public static StatutoryReturnEstimateEngine defaultStatutoryReturnEstimateEngine() {
        return new StatutoryReturnEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingStatutoryReturnEstimateAdjuster(0.25),
                        new TieredStatutoryReturnEstimateAdjuster(
                                new ArrayList<>(List.of(315.0, 3677.0, 9578.0)),
                                new ArrayList<>(List.of(0.89, 0.87, 0.83))),
                        new PercentStatutoryReturnEstimateAdjuster(6.6))),
                new ArrayList<>(),
                0.1,
                12669.7);
    }
}
