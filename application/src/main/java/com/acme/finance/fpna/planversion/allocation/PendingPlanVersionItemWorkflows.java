package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingPlanVersionItemWorkflows {
    private PendingPlanVersionItemWorkflows() {}

    public static PendingPlanVersionItemService newPendingPlanVersionItemService(PendingPlanVersionItemStore store, Clock clock, Registry flags) {
        return new PendingPlanVersionItemService(
                store,
                PendingPlanVersionItemRules.defaultPendingPlanVersionItemValidator(),
                clock,
                new ArrayList<>(),
                PendingPlanVersionItemEngines.defaultPendingPlanVersionItemEngine(flags));
    }
}
