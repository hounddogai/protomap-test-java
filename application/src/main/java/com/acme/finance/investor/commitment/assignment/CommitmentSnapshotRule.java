package com.acme.finance.investor.commitment.assignment;

import java.util.List;

/** A rule a commitment snapshot must pass. Check returns its problems, or none. */
public interface CommitmentSnapshotRule {
    List<String> check(CommitmentSnapshot item);
}
