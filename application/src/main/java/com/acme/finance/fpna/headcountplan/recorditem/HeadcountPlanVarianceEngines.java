package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanVarianceEngines {
    private HeadcountPlanVarianceEngines() {}

    public static HeadcountPlanVarianceEngine defaultHeadcountPlanVarianceEngine() {
        return new HeadcountPlanVarianceEngine(
                new ArrayList<>(List.of(
                        new CapHeadcountPlanVarianceAdjuster(29233.0),
                        new RoundingHeadcountPlanVarianceAdjuster(1.0),
                        new PercentHeadcountPlanVarianceAdjuster(-24.7),
                        new HeadcountPlanVarianceBudgetOffsetAdjuster(0.29),
                        new SourceHeadcountPlanVarianceAdjuster(new HashMap<>(Map.of("north", 0.84))),
                        new TieredHeadcountPlanVarianceAdjuster(
                                new ArrayList<>(List.of(5710.0, 7807.0)),
                                new ArrayList<>(List.of(1.07, 1.01))))),
                new ArrayList<>(),
                2.4,
                1314.6);
    }
}
