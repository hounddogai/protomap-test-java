package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedApprovalChainSnapshotWorkflows {
    private WeightedApprovalChainSnapshotWorkflows() {}

    public static WeightedApprovalChainSnapshotManager newWeightedApprovalChainSnapshotManager(WeightedApprovalChainSnapshotStore store, Clock clock) {
        return new WeightedApprovalChainSnapshotManager(
                store,
                WeightedApprovalChainSnapshotRules.defaultWeightedApprovalChainSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
