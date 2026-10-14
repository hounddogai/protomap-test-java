package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LimitBreachSegmentWorkflows {
    private LimitBreachSegmentWorkflows() {}

    public static LimitBreachSegmentWorkflow newLimitBreachSegmentWorkflow(LimitBreachSegmentStore store, Clock clock, Registry flags) {
        return new LimitBreachSegmentWorkflow(
                store,
                LimitBreachSegmentRules.defaultLimitBreachSegmentValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachSegmentEngines.defaultLimitBreachSegmentEngine(flags));
    }
}
