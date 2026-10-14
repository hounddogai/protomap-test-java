package com.acme.finance.investor.commitment.score;

import java.util.List;

/** A rule a commitment cycle must pass. Check returns its problems, or none. */
public interface CommitmentCycleRule {
    List<String> check(CommitmentCycle item);
}
