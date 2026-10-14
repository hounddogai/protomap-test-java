package com.acme.finance.investor.commitment.snapshot;

import java.util.List;

/** A rule a pending commitment snapshot must pass. Check returns its problems, or none. */
public interface PendingCommitmentSnapshotRule {
    List<String> check(PendingCommitmentSnapshot item);
}
