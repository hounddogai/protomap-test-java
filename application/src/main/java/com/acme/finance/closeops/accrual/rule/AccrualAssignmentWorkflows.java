package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualAssignmentWorkflows {
    private AccrualAssignmentWorkflows() {}

    public static AccrualAssignmentManager newAccrualAssignmentManager(AccrualAssignmentStore store, Clock clock) {
        return new AccrualAssignmentManager(
                store,
                AccrualAssignmentRules.defaultAccrualAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
