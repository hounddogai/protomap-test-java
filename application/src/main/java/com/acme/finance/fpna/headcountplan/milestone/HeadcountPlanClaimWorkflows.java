package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanClaimWorkflows {
    private HeadcountPlanClaimWorkflows() {}

    public static HeadcountPlanClaimCoordinator newHeadcountPlanClaimCoordinator(HeadcountPlanClaimStore store, Clock clock, Registry flags) {
        return new HeadcountPlanClaimCoordinator(
                store,
                HeadcountPlanClaimRules.defaultHeadcountPlanClaimValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanClaimEngines.defaultHeadcountPlanClaimEngine(flags));
    }
}
