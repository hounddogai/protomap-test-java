package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CommitmentProfileWorkflows {
    private CommitmentProfileWorkflows() {}

    public static CommitmentProfileWorkflow newCommitmentProfileWorkflow(CommitmentProfileStore store, Clock clock) {
        return new CommitmentProfileWorkflow(
                store,
                CommitmentProfileRules.defaultCommitmentProfileValidator(),
                clock,
                new ArrayList<>(),
                CommitmentProfileEngines.defaultCommitmentProfileEngine());
    }
}
