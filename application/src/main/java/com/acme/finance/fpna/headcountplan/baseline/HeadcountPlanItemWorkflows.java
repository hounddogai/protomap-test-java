package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanItemWorkflows {
    private HeadcountPlanItemWorkflows() {}

    public static HeadcountPlanItemDesk newHeadcountPlanItemDesk(HeadcountPlanItemStore store, Clock clock) {
        return new HeadcountPlanItemDesk(
                store,
                HeadcountPlanItemRules.defaultHeadcountPlanItemValidator(),
                clock,
                new ArrayList<>());
    }
}
