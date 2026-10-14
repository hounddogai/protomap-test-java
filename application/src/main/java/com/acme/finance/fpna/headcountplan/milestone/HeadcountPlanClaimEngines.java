package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanClaimEngines {
    private HeadcountPlanClaimEngines() {}

    public static HeadcountPlanClaimEngine defaultHeadcountPlanClaimEngine(Registry flags) {
        return new HeadcountPlanClaimEngine(
                new ArrayList<>(List.of(
                        new CapHeadcountPlanClaimAdjuster(18648.0),
                        new MinimumHeadcountPlanClaimAdjuster(50.0),
                        new FlaggedHeadcountPlanClaimAdjuster(flags, "headcount-plan-claim-tiered", 8.4),
                        new RoundingHeadcountPlanClaimAdjuster(0.25))),
                new ArrayList<>(),
                0.8,
                88826.7);
    }
}
