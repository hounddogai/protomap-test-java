package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanBaselineWorkflows {
    private HeadcountPlanBaselineWorkflows() {}

    public static HeadcountPlanBaselineManager newHeadcountPlanBaselineManager(HeadcountPlanBaselineStore store, Clock clock, Registry flags) {
        return new HeadcountPlanBaselineManager(
                store,
                HeadcountPlanBaselineRules.defaultHeadcountPlanBaselineValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanBaselineEngines.defaultHeadcountPlanBaselineEngine(flags));
    }
}
