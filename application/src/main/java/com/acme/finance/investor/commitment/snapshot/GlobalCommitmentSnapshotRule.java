package com.acme.finance.investor.commitment.snapshot;

import java.util.List;

/** A rule a global commitment snapshot must pass. Check returns its problems, or none. */
public interface GlobalCommitmentSnapshotRule {
    List<String> check(GlobalCommitmentSnapshot item);
}
