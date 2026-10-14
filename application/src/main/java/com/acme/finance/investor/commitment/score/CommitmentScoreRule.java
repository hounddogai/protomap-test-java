package com.acme.finance.investor.commitment.score;

import java.util.List;

/** A rule a commitment score must pass. Check returns its problems, or none. */
public interface CommitmentScoreRule {
    List<String> check(CommitmentScore item);
}
