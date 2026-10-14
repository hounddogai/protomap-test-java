package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CommitmentTargetWorkflows {
    private CommitmentTargetWorkflows() {}

    public static CommitmentTargetWorkflow newCommitmentTargetWorkflow(CommitmentTargetStore store, Clock clock) {
        return new CommitmentTargetWorkflow(
                store,
                CommitmentTargetRules.defaultCommitmentTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
