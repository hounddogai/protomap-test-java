package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanAdjustmentWorkflows {
    private HeadcountPlanAdjustmentWorkflows() {}

    public static HeadcountPlanAdjustmentDesk newHeadcountPlanAdjustmentDesk(HeadcountPlanAdjustmentStore store, Clock clock) {
        return new HeadcountPlanAdjustmentDesk(
                store,
                HeadcountPlanAdjustmentRules.defaultHeadcountPlanAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanAdjustmentEngines.defaultHeadcountPlanAdjustmentEngine());
    }
}
