package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PlanVersionSlotWorkflows {
    private PlanVersionSlotWorkflows() {}

    public static PlanVersionSlotDesk newPlanVersionSlotDesk(PlanVersionSlotStore store, Clock clock) {
        return new PlanVersionSlotDesk(
                store,
                PlanVersionSlotRules.defaultPlanVersionSlotValidator(),
                clock,
                new ArrayList<>(),
                PlanVersionSlotEngines.defaultPlanVersionSlotEngine());
    }
}
