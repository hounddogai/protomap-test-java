package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultReconciliationSnapshotWorkflows {
    private DefaultReconciliationSnapshotWorkflows() {}

    public static DefaultReconciliationSnapshotManager newDefaultReconciliationSnapshotManager(DefaultReconciliationSnapshotStore store, Clock clock) {
        return new DefaultReconciliationSnapshotManager(
                store,
                DefaultReconciliationSnapshotRules.defaultDefaultReconciliationSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
