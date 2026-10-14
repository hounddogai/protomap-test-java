package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CommitmentTierWorkflows {
    private CommitmentTierWorkflows() {}

    public static CommitmentTierWorkflow newCommitmentTierWorkflow(CommitmentTierStore store, Clock clock) {
        return new CommitmentTierWorkflow(
                store,
                CommitmentTierRules.defaultCommitmentTierValidator(),
                clock,
                new ArrayList<>(),
                CommitmentTierEngines.defaultCommitmentTierEngine());
    }
}
