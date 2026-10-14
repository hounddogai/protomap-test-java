package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LimitBreachBaselineWorkflows {
    private LimitBreachBaselineWorkflows() {}

    public static LimitBreachBaselineManager newLimitBreachBaselineManager(LimitBreachBaselineStore store, Clock clock, Registry flags) {
        return new LimitBreachBaselineManager(
                store,
                LimitBreachBaselineRules.defaultLimitBreachBaselineValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachBaselineEngines.defaultLimitBreachBaselineEngine(flags));
    }
}
