package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyAccrualSnapshotWorkflows {
    private LegacyAccrualSnapshotWorkflows() {}

    public static LegacyAccrualSnapshotWorkflow newLegacyAccrualSnapshotWorkflow(LegacyAccrualSnapshotStore store, Clock clock) {
        return new LegacyAccrualSnapshotWorkflow(
                store,
                LegacyAccrualSnapshotRules.defaultLegacyAccrualSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
