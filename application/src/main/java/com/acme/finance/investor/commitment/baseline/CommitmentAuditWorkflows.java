package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CommitmentAuditWorkflows {
    private CommitmentAuditWorkflows() {}

    public static CommitmentAuditCoordinator newCommitmentAuditCoordinator(CommitmentAuditStore store, Clock clock) {
        return new CommitmentAuditCoordinator(
                store,
                CommitmentAuditRules.defaultCommitmentAuditValidator(),
                clock,
                new ArrayList<>());
    }
}
