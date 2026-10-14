package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.List;

/** A rule a scheduled commitment snapshot must pass. Check returns its problems, or none. */
public interface ScheduledCommitmentSnapshotRule {
    List<String> check(ScheduledCommitmentSnapshot item);
}
