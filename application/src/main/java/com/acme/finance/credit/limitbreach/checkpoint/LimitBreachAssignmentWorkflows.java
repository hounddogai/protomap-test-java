package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachAssignmentWorkflows {
    private LimitBreachAssignmentWorkflows() {}

    public static LimitBreachAssignmentDesk newLimitBreachAssignmentDesk(LimitBreachAssignmentStore store, Clock clock) {
        return new LimitBreachAssignmentDesk(
                store,
                LimitBreachAssignmentRules.defaultLimitBreachAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
