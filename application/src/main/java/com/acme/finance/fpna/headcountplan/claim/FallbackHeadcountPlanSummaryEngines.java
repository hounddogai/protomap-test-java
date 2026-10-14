package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackHeadcountPlanSummaryEngines {
    private FallbackHeadcountPlanSummaryEngines() {}

    public static FallbackHeadcountPlanSummaryEngine defaultFallbackHeadcountPlanSummaryEngine(Registry flags) {
        return new FallbackHeadcountPlanSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackHeadcountPlanSummaryAdjuster(2.5),
                        new UnitFallbackHeadcountPlanSummaryAdjuster(new HashMap<>(Map.of("retail", 1.1, "central", 0.94))),
                        new FlaggedFallbackHeadcountPlanSummaryAdjuster(flags, "fallback-headcount-plan-summary-seasonal", -5.7),
                        new RoundingFallbackHeadcountPlanSummaryAdjuster(0.05),
                        new MinimumFallbackHeadcountPlanSummaryAdjuster(35.3))),
                new ArrayList<>(),
                2.6,
                60640.8);
    }
}
