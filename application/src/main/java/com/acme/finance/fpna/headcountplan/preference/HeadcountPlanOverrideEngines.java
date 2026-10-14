package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanOverrideEngines {
    private HeadcountPlanOverrideEngines() {}

    public static HeadcountPlanOverrideEngine defaultHeadcountPlanOverrideEngine(Registry flags) {
        return new HeadcountPlanOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredHeadcountPlanOverrideAdjuster(
                                new ArrayList<>(List.of(2969.0, 5236.0, 5803.0, 8472.0)),
                                new ArrayList<>(List.of(1.01, 1.01, 0.93, 1.19))),
                        new CapHeadcountPlanOverrideAdjuster(42044.0),
                        new PercentHeadcountPlanOverrideAdjuster(-16.2),
                        new RoundingHeadcountPlanOverrideAdjuster(1.0),
                        new MinimumHeadcountPlanOverrideAdjuster(13.5),
                        new FlaggedHeadcountPlanOverrideAdjuster(flags, "headcount-plan-override-regional", 2.1))),
                new ArrayList<>(),
                2.1,
                66044.7);
    }
}
