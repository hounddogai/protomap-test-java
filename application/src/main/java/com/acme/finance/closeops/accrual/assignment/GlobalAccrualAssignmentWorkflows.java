package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalAccrualAssignmentWorkflows {
    private GlobalAccrualAssignmentWorkflows() {}

    public static GlobalAccrualAssignmentCoordinator newGlobalAccrualAssignmentCoordinator(GlobalAccrualAssignmentStore store, Clock clock) {
        return new GlobalAccrualAssignmentCoordinator(
                store,
                GlobalAccrualAssignmentRules.defaultGlobalAccrualAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
