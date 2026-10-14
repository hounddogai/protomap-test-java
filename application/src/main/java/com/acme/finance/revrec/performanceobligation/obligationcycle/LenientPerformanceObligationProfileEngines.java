package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPerformanceObligationProfileEngines {
    private LenientPerformanceObligationProfileEngines() {}

    public static LenientPerformanceObligationProfileEngine defaultLenientPerformanceObligationProfileEngine() {
        return new LenientPerformanceObligationProfileEngine(
                new ArrayList<>(List.of(
                        new NameLenientPerformanceObligationProfileAdjuster(new HashMap<>(Map.of("north", 0.86, "west", 0.89))),
                        new CapLenientPerformanceObligationProfileAdjuster(5320.0),
                        new LenientPerformanceObligationProfileTenorDaysOffsetAdjuster(0.51),
                        new TieredLenientPerformanceObligationProfileAdjuster(
                                new ArrayList<>(List.of(4931.0, 6269.0, 8676.0)),
                                new ArrayList<>(List.of(1.08, 0.92, 0.88))),
                        new PercentLenientPerformanceObligationProfileAdjuster(23.0))),
                new ArrayList<>(),
                3.2,
                79139.6);
    }
}
