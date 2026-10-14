package com.acme.finance.investor.commitment.target;

import java.util.List;

/** A rule a seasonal commitment assignment must pass. Check returns its problems, or none. */
public interface SeasonalCommitmentAssignmentRule {
    List<String> check(SeasonalCommitmentAssignment item);
}
