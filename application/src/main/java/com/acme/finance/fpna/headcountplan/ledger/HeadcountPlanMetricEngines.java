package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanMetricEngines {
    private HeadcountPlanMetricEngines() {}

    public static HeadcountPlanMetricEngine defaultHeadcountPlanMetricEngine(Registry flags) {
        return new HeadcountPlanMetricEngine(
                new ArrayList<>(List.of(
                        new FlaggedHeadcountPlanMetricAdjuster(flags, "headcount-plan-metric-primary", -6.3),
                        new RoundingHeadcountPlanMetricAdjuster(0.05),
                        new MinimumHeadcountPlanMetricAdjuster(5.3))),
                new ArrayList<>(),
                4.3,
                87375.1);
    }
}
