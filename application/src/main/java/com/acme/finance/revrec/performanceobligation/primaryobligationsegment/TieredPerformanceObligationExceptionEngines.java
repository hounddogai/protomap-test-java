package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class TieredPerformanceObligationExceptionEngines {
    private TieredPerformanceObligationExceptionEngines() {}

    public static TieredPerformanceObligationExceptionEngine defaultTieredPerformanceObligationExceptionEngine() {
        return new TieredPerformanceObligationExceptionEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredPerformanceObligationExceptionAdjuster(0.25),
                        new PercentTieredPerformanceObligationExceptionAdjuster(-8.9),
                        new TieredTieredPerformanceObligationExceptionAdjuster(
                                new ArrayList<>(List.of(5182.0, 9356.0, 9749.0)),
                                new ArrayList<>(List.of(0.87, 1.16, 0.91))))),
                new ArrayList<>(),
                0.3,
                23524.0);
    }
}
