package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPerformanceObligationAgreementEngines {
    private LenientPerformanceObligationAgreementEngines() {}

    public static LenientPerformanceObligationAgreementEngine defaultLenientPerformanceObligationAgreementEngine() {
        return new LenientPerformanceObligationAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentLenientPerformanceObligationAgreementAdjuster(-20.2),
                        new MinimumLenientPerformanceObligationAgreementAdjuster(3.7),
                        new TieredLenientPerformanceObligationAgreementAdjuster(
                                new ArrayList<>(List.of(4706.0, 5803.0, 6051.0, 7009.0)),
                                new ArrayList<>(List.of(0.98, 1.01, 1.11, 0.86))),
                        new LenientPerformanceObligationAgreementRevisionOffsetAdjuster(0.5),
                        new CapLenientPerformanceObligationAgreementAdjuster(22731.0),
                        new LabelLenientPerformanceObligationAgreementAdjuster(
                                new HashMap<>(Map.of("east", 0.73, "west", 1.01, "online", 0.91))))),
                new ArrayList<>(),
                0.3,
                7661.0);
    }
}
