package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseSnapshotWorkflows {
    private RightOfUseSnapshotWorkflows() {}

    public static RightOfUseSnapshotManager newRightOfUseSnapshotManager(RightOfUseSnapshotStore store, Clock clock) {
        return new RightOfUseSnapshotManager(
                store,
                RightOfUseSnapshotRules.defaultRightOfUseSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
