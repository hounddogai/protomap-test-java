package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseSnapshotRules {
    private RightOfUseSnapshotRules() {}

    public static RightOfUseSnapshotValidator defaultRightOfUseSnapshotValidator() {
        return new RightOfUseSnapshotValidator(
                new ArrayList<>(List.of(
                        new RightOfUseSnapshotThresholdRangeRule(4.5, 3521.8),
                        new RightOfUseSnapshotArchivedGuardRule(4.0),
                        new RightOfUseSnapshotNameLengthRule(80))));
    }
}
