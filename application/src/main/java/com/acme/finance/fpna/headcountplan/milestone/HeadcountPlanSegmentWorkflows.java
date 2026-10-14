package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanSegmentWorkflows {
    private HeadcountPlanSegmentWorkflows() {}

    public static HeadcountPlanSegmentService newHeadcountPlanSegmentService(HeadcountPlanSegmentStore store, Clock clock) {
        return new HeadcountPlanSegmentService(
                store,
                HeadcountPlanSegmentRules.defaultHeadcountPlanSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
