package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientPlanVersionAdjustmentWorkflows {
    private LenientPlanVersionAdjustmentWorkflows() {}

    public static LenientPlanVersionAdjustmentCoordinator newLenientPlanVersionAdjustmentCoordinator(LenientPlanVersionAdjustmentStore store, Clock clock, Registry flags) {
        return new LenientPlanVersionAdjustmentCoordinator(
                store,
                LenientPlanVersionAdjustmentRules.defaultLenientPlanVersionAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                LenientPlanVersionAdjustmentEngines.defaultLenientPlanVersionAdjustmentEngine(flags));
    }
}
