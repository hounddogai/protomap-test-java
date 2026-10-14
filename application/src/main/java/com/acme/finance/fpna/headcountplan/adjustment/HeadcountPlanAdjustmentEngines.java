package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanAdjustmentEngines {
    private HeadcountPlanAdjustmentEngines() {}

    public static HeadcountPlanAdjustmentEngine defaultHeadcountPlanAdjustmentEngine() {
        return new HeadcountPlanAdjustmentEngine(
                new ArrayList<>(List.of(
                        new HeadcountPlanAdjustmentValueDateOffsetAdjuster(0.67),
                        new MinimumHeadcountPlanAdjustmentAdjuster(15.9),
                        new CapHeadcountPlanAdjustmentAdjuster(6041.0))),
                new ArrayList<>(),
                2.9,
                32893.0);
    }
}
