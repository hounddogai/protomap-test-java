package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachAdjustmentWorkflows {
    private LimitBreachAdjustmentWorkflows() {}

    public static LimitBreachAdjustmentService newLimitBreachAdjustmentService(LimitBreachAdjustmentStore store, Clock clock) {
        return new LimitBreachAdjustmentService(
                store,
                LimitBreachAdjustmentRules.defaultLimitBreachAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachAdjustmentEngines.defaultLimitBreachAdjustmentEngine());
    }
}
