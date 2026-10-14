package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationProfileEngines {
    private PerformanceObligationProfileEngines() {}

    public static PerformanceObligationProfileEngine defaultPerformanceObligationProfileEngine(Registry flags) {
        return new PerformanceObligationProfileEngine(
                new ArrayList<>(List.of(
                        new PercentPerformanceObligationProfileAdjuster(-6.5),
                        new TitlePerformanceObligationProfileAdjuster(new HashMap<>(Map.of("west", 1.28, "central", 1.25))),
                        new CapPerformanceObligationProfileAdjuster(48869.0),
                        new FlaggedPerformanceObligationProfileAdjuster(flags, "performance-obligation-profile-capped", -5.1),
                        new TieredPerformanceObligationProfileAdjuster(
                                new ArrayList<>(List.of(3631.0, 7876.0)),
                                new ArrayList<>(List.of(0.99, 0.88))),
                        new RoundingPerformanceObligationProfileAdjuster(1.0))),
                new ArrayList<>(),
                3.7,
                8374.9);
    }
}
