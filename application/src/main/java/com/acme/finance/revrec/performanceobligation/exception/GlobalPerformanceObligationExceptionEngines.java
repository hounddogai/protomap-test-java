package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationExceptionEngines {
    private GlobalPerformanceObligationExceptionEngines() {}

    public static GlobalPerformanceObligationExceptionEngine defaultGlobalPerformanceObligationExceptionEngine(Registry flags) {
        return new GlobalPerformanceObligationExceptionEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalPerformanceObligationExceptionAdjuster(28.5),
                        new FlaggedGlobalPerformanceObligationExceptionAdjuster(
                                flags,
                                "global-performance-obligation-exception-fallback",
                                -5.6),
                        new PercentGlobalPerformanceObligationExceptionAdjuster(24.2),
                        new GlobalPerformanceObligationExceptionTaxRateOffsetAdjuster(0.89),
                        new CapGlobalPerformanceObligationExceptionAdjuster(44640.0),
                        new TieredGlobalPerformanceObligationExceptionAdjuster(
                                new ArrayList<>(List.of(1960.0, 2059.0, 8532.0)),
                                new ArrayList<>(List.of(1.13, 0.85, 1.0))))),
                new ArrayList<>(),
                4.9,
                52609.2);
    }
}
