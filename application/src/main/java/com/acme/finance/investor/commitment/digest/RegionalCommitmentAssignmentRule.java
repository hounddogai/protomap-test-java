package com.acme.finance.investor.commitment.digest;

import java.util.List;

/** A rule a regional commitment assignment must pass. Check returns its problems, or none. */
public interface RegionalCommitmentAssignmentRule {
    List<String> check(RegionalCommitmentAssignment item);
}
