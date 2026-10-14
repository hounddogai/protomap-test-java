package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralSnapshotWorkflows {
    private DeferralSnapshotWorkflows() {}

    public static DeferralSnapshotWorkflow newDeferralSnapshotWorkflow(DeferralSnapshotStore store, Clock clock) {
        return new DeferralSnapshotWorkflow(
                store,
                DeferralSnapshotRules.defaultDeferralSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
