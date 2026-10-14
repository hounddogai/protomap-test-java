package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPerformanceObligationPreferenceEngines {
    private LegacyPerformanceObligationPreferenceEngines() {}

    public static LegacyPerformanceObligationPreferenceEngine defaultLegacyPerformanceObligationPreferenceEngine() {
        return new LegacyPerformanceObligationPreferenceEngine(
                new ArrayList<>(List.of(
                        new LegacyPerformanceObligationPreferencePrincipalOffsetAdjuster(1.72),
                        new PercentLegacyPerformanceObligationPreferenceAdjuster(-11.8),
                        new RoundingLegacyPerformanceObligationPreferenceAdjuster(1.0))),
                new ArrayList<>(),
                0.2,
                70570.7);
    }
}
