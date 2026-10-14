package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientHeadcountPlanSummaryWorkflows {
    private LenientHeadcountPlanSummaryWorkflows() {}

    public static LenientHeadcountPlanSummaryWorkflow newLenientHeadcountPlanSummaryWorkflow(LenientHeadcountPlanSummaryStore store, Clock clock) {
        return new LenientHeadcountPlanSummaryWorkflow(
                store,
                LenientHeadcountPlanSummaryRules.defaultLenientHeadcountPlanSummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
