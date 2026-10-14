package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachBatchWorkflows {
    private LimitBreachBatchWorkflows() {}

    public static LimitBreachBatchCoordinator newLimitBreachBatchCoordinator(LimitBreachBatchStore store, Clock clock) {
        return new LimitBreachBatchCoordinator(
                store,
                LimitBreachBatchRules.defaultLimitBreachBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
