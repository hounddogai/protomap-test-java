package com.acme.finance.investor.commitment.assignment;

import java.util.List;

/** A rule a primary commitment assignment must pass. Check returns its problems, or none. */
public interface PrimaryCommitmentAssignmentRule {
    List<String> check(PrimaryCommitmentAssignment item);
}
