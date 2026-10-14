package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictPerformanceObligationPlanEngines {
    private StrictPerformanceObligationPlanEngines() {}

    public static StrictPerformanceObligationPlanEngine defaultStrictPerformanceObligationPlanEngine(Registry flags) {
        return new StrictPerformanceObligationPlanEngine(
                new ArrayList<>(List.of(
                        new UnitStrictPerformanceObligationPlanAdjuster(new HashMap<>(Map.of("west", 1.37))),
                        new PercentStrictPerformanceObligationPlanAdjuster(10.6),
                        new TieredStrictPerformanceObligationPlanAdjuster(
                                new ArrayList<>(List.of(778.0, 4213.0, 7105.0, 7310.0)),
                                new ArrayList<>(List.of(1.1, 0.93, 1.04, 0.94))),
                        new FlaggedStrictPerformanceObligationPlanAdjuster(
                                flags,
                                "strict-performance-obligation-plan-seasonal",
                                -5.4),
                        new StrictPerformanceObligationPlanFxRateOffsetAdjuster(0.86),
                        new CapStrictPerformanceObligationPlanAdjuster(17692.0))),
                new ArrayList<>(),
                3.4,
                17060.6);
    }
}
