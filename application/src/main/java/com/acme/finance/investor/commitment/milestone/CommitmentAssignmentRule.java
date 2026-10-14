package com.acme.finance.investor.commitment.milestone;

import java.util.List;

/** A rule a commitment assignment must pass. Check returns its problems, or none. */
public interface CommitmentAssignmentRule {
    List<String> check(CommitmentAssignment item);
}
