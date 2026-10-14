package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedPlanVersionItemWorkflows {
    private CappedPlanVersionItemWorkflows() {}

    public static CappedPlanVersionItemDesk newCappedPlanVersionItemDesk(CappedPlanVersionItemStore store, Clock clock) {
        return new CappedPlanVersionItemDesk(
                store,
                CappedPlanVersionItemRules.defaultCappedPlanVersionItemValidator(),
                clock,
                new ArrayList<>(),
                CappedPlanVersionItemEngines.defaultCappedPlanVersionItemEngine());
    }
}
