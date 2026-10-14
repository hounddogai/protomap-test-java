package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingCreditLineSnapshotWorkflows {
    private PendingCreditLineSnapshotWorkflows() {}

    public static PendingCreditLineSnapshotManager newPendingCreditLineSnapshotManager(PendingCreditLineSnapshotStore store, Clock clock) {
        return new PendingCreditLineSnapshotManager(
                store,
                PendingCreditLineSnapshotRules.defaultPendingCreditLineSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
