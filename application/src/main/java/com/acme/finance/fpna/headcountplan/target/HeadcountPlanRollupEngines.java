package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanRollupEngines {
    private HeadcountPlanRollupEngines() {}

    public static HeadcountPlanRollupEngine defaultHeadcountPlanRollupEngine() {
        return new HeadcountPlanRollupEngine(
                new ArrayList<>(List.of(
                        new TieredHeadcountPlanRollupAdjuster(
                                new ArrayList<>(List.of(3838.0, 6585.0, 8799.0)),
                                new ArrayList<>(List.of(1.13, 0.89, 0.83))),
                        new RoundingHeadcountPlanRollupAdjuster(0.05),
                        new MinimumHeadcountPlanRollupAdjuster(19.4))),
                new ArrayList<>(),
                2.1,
                86247.9);
    }
}
