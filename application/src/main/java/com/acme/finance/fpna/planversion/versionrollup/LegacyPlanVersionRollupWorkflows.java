package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyPlanVersionRollupWorkflows {
    private LegacyPlanVersionRollupWorkflows() {}

    public static LegacyPlanVersionRollupWorkflow newLegacyPlanVersionRollupWorkflow(LegacyPlanVersionRollupStore store, Clock clock, Registry flags) {
        return new LegacyPlanVersionRollupWorkflow(
                store,
                LegacyPlanVersionRollupRules.defaultLegacyPlanVersionRollupValidator(),
                clock,
                new ArrayList<>(),
                LegacyPlanVersionRollupEngines.defaultLegacyPlanVersionRollupEngine(flags));
    }
}
