package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CommitmentAssignmentWorkflows {
    private CommitmentAssignmentWorkflows() {}

    public static CommitmentAssignmentCoordinator newCommitmentAssignmentCoordinator(CommitmentAssignmentStore store, Clock clock) {
        return new CommitmentAssignmentCoordinator(
                store,
                CommitmentAssignmentRules.defaultCommitmentAssignmentValidator(),
                clock,
                new ArrayList<>(),
                CommitmentAssignmentEngines.defaultCommitmentAssignmentEngine());
    }
}
