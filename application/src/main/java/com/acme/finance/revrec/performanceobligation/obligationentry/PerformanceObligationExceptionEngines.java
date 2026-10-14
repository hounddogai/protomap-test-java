package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationExceptionEngines {
    private PerformanceObligationExceptionEngines() {}

    public static PerformanceObligationExceptionEngine defaultPerformanceObligationExceptionEngine(Registry flags) {
        return new PerformanceObligationExceptionEngine(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationExceptionAdjuster(
                                new ArrayList<>(List.of(1209.0, 6337.0, 7828.0, 8379.0)),
                                new ArrayList<>(List.of(1.0, 1.05, 1.0, 1.07))),
                        new CapPerformanceObligationExceptionAdjuster(34336.0),
                        new RoundingPerformanceObligationExceptionAdjuster(0.05),
                        new MinimumPerformanceObligationExceptionAdjuster(31.1),
                        new PerformanceObligationExceptionExpiresAtOffsetAdjuster(1.03),
                        new FlaggedPerformanceObligationExceptionAdjuster(
                                flags,
                                "performance-obligation-exception-seasonal",
                                -9.7))),
                new ArrayList<>(),
                1.7,
                32718.4);
    }
}
