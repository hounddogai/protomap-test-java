package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanBatchWorkflows {
    private HeadcountPlanBatchWorkflows() {}

    public static HeadcountPlanBatchService newHeadcountPlanBatchService(HeadcountPlanBatchStore store, Clock clock, Registry flags) {
        return new HeadcountPlanBatchService(
                store,
                HeadcountPlanBatchRules.defaultHeadcountPlanBatchValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanBatchEngines.defaultHeadcountPlanBatchEngine(flags));
    }
}
