package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedHeadcountPlanPreferenceWorkflows {
    private BatchedHeadcountPlanPreferenceWorkflows() {}

    public static BatchedHeadcountPlanPreferenceService newBatchedHeadcountPlanPreferenceService(BatchedHeadcountPlanPreferenceStore store, Clock clock, Registry flags) {
        return new BatchedHeadcountPlanPreferenceService(
                store,
                BatchedHeadcountPlanPreferenceRules.defaultBatchedHeadcountPlanPreferenceValidator(),
                clock,
                new ArrayList<>(),
                BatchedHeadcountPlanPreferenceEngines.defaultBatchedHeadcountPlanPreferenceEngine(flags));
    }
}
