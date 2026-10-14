package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingReconciliationSegmentWorkflows {
    private RollingReconciliationSegmentWorkflows() {}

    public static RollingReconciliationSegmentCoordinator newRollingReconciliationSegmentCoordinator(RollingReconciliationSegmentStore store, Clock clock) {
        return new RollingReconciliationSegmentCoordinator(
                store,
                RollingReconciliationSegmentRules.defaultRollingReconciliationSegmentValidator(),
                clock,
                new ArrayList<>(),
                RollingReconciliationSegmentEngines.defaultRollingReconciliationSegmentEngine());
    }
}
