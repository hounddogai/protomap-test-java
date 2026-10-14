package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanPreferenceWorkflows {
    private HeadcountPlanPreferenceWorkflows() {}

    public static HeadcountPlanPreferenceService newHeadcountPlanPreferenceService(HeadcountPlanPreferenceStore store, Clock clock, Registry flags) {
        return new HeadcountPlanPreferenceService(
                store,
                HeadcountPlanPreferenceRules.defaultHeadcountPlanPreferenceValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanPreferenceEngines.defaultHeadcountPlanPreferenceEngine(flags));
    }
}
