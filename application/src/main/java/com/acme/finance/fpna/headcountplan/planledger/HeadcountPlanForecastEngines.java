package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanForecastEngines {
    private HeadcountPlanForecastEngines() {}

    public static HeadcountPlanForecastEngine defaultHeadcountPlanForecastEngine(Registry flags) {
        return new HeadcountPlanForecastEngine(
                new ArrayList<>(List.of(
                        new MinimumHeadcountPlanForecastAdjuster(8.9),
                        new HeadcountPlanForecastVersionOffsetAdjuster(0.57),
                        new FlaggedHeadcountPlanForecastAdjuster(flags, "headcount-plan-forecast-batched", -7.1))),
                new ArrayList<>(),
                3.4,
                82722.8);
    }
}
