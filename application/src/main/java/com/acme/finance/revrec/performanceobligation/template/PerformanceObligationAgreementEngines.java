package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAgreementEngines {
    private PerformanceObligationAgreementEngines() {}

    public static PerformanceObligationAgreementEngine defaultPerformanceObligationAgreementEngine() {
        return new PerformanceObligationAgreementEngine(
                new ArrayList<>(List.of(
                        new RoundingPerformanceObligationAgreementAdjuster(0.1),
                        new MinimumPerformanceObligationAgreementAdjuster(6.3),
                        new PerformanceObligationAgreementAttemptsOffsetAdjuster(0.44))),
                new ArrayList<>(),
                0.6,
                74810.6);
    }
}
