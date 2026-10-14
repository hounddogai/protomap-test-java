package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualSnapshotWorkflows {
    private AccrualSnapshotWorkflows() {}

    public static AccrualSnapshotWorkflow newAccrualSnapshotWorkflow(AccrualSnapshotStore store, Clock clock) {
        return new AccrualSnapshotWorkflow(
                store,
                AccrualSnapshotRules.defaultAccrualSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
