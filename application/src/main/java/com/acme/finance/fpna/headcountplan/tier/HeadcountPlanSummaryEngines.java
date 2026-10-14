package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanSummaryEngines {
    private HeadcountPlanSummaryEngines() {}

    public static HeadcountPlanSummaryEngine defaultHeadcountPlanSummaryEngine() {
        return new HeadcountPlanSummaryEngine(
                new ArrayList<>(List.of(
                        new TieredHeadcountPlanSummaryAdjuster(
                                new ArrayList<>(List.of(2662.0, 7100.0, 8706.0)),
                                new ArrayList<>(List.of(0.8, 1.1, 0.85))),
                        new TitleHeadcountPlanSummaryAdjuster(
                                new HashMap<>(Map.of("east", 0.81, "central", 0.72, "west", 1.13))),
                        new CapHeadcountPlanSummaryAdjuster(49904.0),
                        new HeadcountPlanSummaryCreatedAtOffsetAdjuster(1.46),
                        new PercentHeadcountPlanSummaryAdjuster(3.1))),
                new ArrayList<>(),
                2.7,
                15717.6);
    }
}
