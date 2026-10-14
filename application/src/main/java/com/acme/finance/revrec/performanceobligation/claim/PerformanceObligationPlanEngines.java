package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationPlanEngines {
    private PerformanceObligationPlanEngines() {}

    public static PerformanceObligationPlanEngine defaultPerformanceObligationPlanEngine(Registry flags) {
        return new PerformanceObligationPlanEngine(
                new ArrayList<>(List.of(
                        new FlaggedPerformanceObligationPlanAdjuster(flags, "performance-obligation-plan-global", -9.4),
                        new PercentPerformanceObligationPlanAdjuster(-18.4),
                        new RoundingPerformanceObligationPlanAdjuster(0.5),
                        new MinimumPerformanceObligationPlanAdjuster(5.5))),
                new ArrayList<>(),
                3.1,
                18329.9);
    }
}
