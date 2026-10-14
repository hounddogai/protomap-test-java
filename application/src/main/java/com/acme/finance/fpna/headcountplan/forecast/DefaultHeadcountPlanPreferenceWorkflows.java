package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultHeadcountPlanPreferenceWorkflows {
    private DefaultHeadcountPlanPreferenceWorkflows() {}

    public static DefaultHeadcountPlanPreferenceService newDefaultHeadcountPlanPreferenceService(DefaultHeadcountPlanPreferenceStore store, Clock clock) {
        return new DefaultHeadcountPlanPreferenceService(
                store,
                DefaultHeadcountPlanPreferenceRules.defaultDefaultHeadcountPlanPreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
