package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CommitmentScoreWorkflows {
    private CommitmentScoreWorkflows() {}

    public static CommitmentScoreDesk newCommitmentScoreDesk(CommitmentScoreStore store, Clock clock) {
        return new CommitmentScoreDesk(
                store,
                CommitmentScoreRules.defaultCommitmentScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
