package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalPlanVersionPreferenceWorkflows {
    private GlobalPlanVersionPreferenceWorkflows() {}

    public static GlobalPlanVersionPreferenceWorkflow newGlobalPlanVersionPreferenceWorkflow(GlobalPlanVersionPreferenceStore store, Clock clock, Registry flags) {
        return new GlobalPlanVersionPreferenceWorkflow(
                store,
                GlobalPlanVersionPreferenceRules.defaultGlobalPlanVersionPreferenceValidator(),
                clock,
                new ArrayList<>(),
                GlobalPlanVersionPreferenceEngines.defaultGlobalPlanVersionPreferenceEngine(flags));
    }
}
