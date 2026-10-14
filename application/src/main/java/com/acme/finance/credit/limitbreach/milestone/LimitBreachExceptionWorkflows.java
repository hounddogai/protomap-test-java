package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachExceptionWorkflows {
    private LimitBreachExceptionWorkflows() {}

    public static LimitBreachExceptionWorkflow newLimitBreachExceptionWorkflow(LimitBreachExceptionStore store, Clock clock) {
        return new LimitBreachExceptionWorkflow(
                store,
                LimitBreachExceptionRules.defaultLimitBreachExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
