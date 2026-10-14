package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CommitmentAgreementWorkflows {
    private CommitmentAgreementWorkflows() {}

    public static CommitmentAgreementManager newCommitmentAgreementManager(CommitmentAgreementStore store, Clock clock) {
        return new CommitmentAgreementManager(
                store,
                CommitmentAgreementRules.defaultCommitmentAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
