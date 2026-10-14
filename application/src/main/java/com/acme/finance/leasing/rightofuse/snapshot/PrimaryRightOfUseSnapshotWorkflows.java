package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryRightOfUseSnapshotWorkflows {
    private PrimaryRightOfUseSnapshotWorkflows() {}

    public static PrimaryRightOfUseSnapshotManager newPrimaryRightOfUseSnapshotManager(PrimaryRightOfUseSnapshotStore store, Clock clock) {
        return new PrimaryRightOfUseSnapshotManager(
                store,
                PrimaryRightOfUseSnapshotRules.defaultPrimaryRightOfUseSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
