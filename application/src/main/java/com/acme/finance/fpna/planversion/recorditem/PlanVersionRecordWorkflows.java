package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionRecordWorkflows {
    private PlanVersionRecordWorkflows() {}

    public static PlanVersionRecordWorkflow newPlanVersionRecordWorkflow(PlanVersionRecordStore store, Clock clock) {
        return new PlanVersionRecordWorkflow(
                store,
                PlanVersionRecordRules.defaultPlanVersionRecordValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionRecordEngines.defaultPlanVersionRecordEngine());
    }
}
