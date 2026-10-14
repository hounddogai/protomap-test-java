package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnBundleEngines {
    private StatutoryReturnBundleEngines() {}

    public static StatutoryReturnBundleEngine defaultStatutoryReturnBundleEngine() {
        return new StatutoryReturnBundleEngine(
                new ArrayList<>(List.of(
                        new TitleStatutoryReturnBundleAdjuster(
                                new HashMap<>(Map.of("central", 1.37, "north", 1.22, "retail", 1.15))),
                        new CapStatutoryReturnBundleAdjuster(30622.0),
                        new RoundingStatutoryReturnBundleAdjuster(0.25),
                        new TieredStatutoryReturnBundleAdjuster(
                                new ArrayList<>(List.of(178.0, 207.0, 4260.0, 7149.0)),
                                new ArrayList<>(List.of(0.84, 1.12, 1.09, 0.85))),
                        new MinimumStatutoryReturnBundleAdjuster(2.7),
                        new StatutoryReturnBundleRetriesOffsetAdjuster(0.7))),
                new ArrayList<>(),
                4.6,
                53748.7);
    }
}
