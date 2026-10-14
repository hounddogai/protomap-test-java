package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingHeadcountPlanOverrideWorkflows {
    private PendingHeadcountPlanOverrideWorkflows() {}

    public static PendingHeadcountPlanOverrideDesk newPendingHeadcountPlanOverrideDesk(PendingHeadcountPlanOverrideStore store, Clock clock) {
        return new PendingHeadcountPlanOverrideDesk(
                store,
                PendingHeadcountPlanOverrideRules.defaultPendingHeadcountPlanOverrideValidator(),
                clock,
                new ArrayList<>(),
                PendingHeadcountPlanOverrideEngines.defaultPendingHeadcountPlanOverrideEngine());
    }
}
