package com.acme.finance.investor.commitment.commitmentsnapshot;

/** One step of the scheduled commitment snapshot calculation. */
public interface ScheduledCommitmentSnapshotStep {
    String describe();

    double adjust(ScheduledCommitmentSnapshot item, double value);
}
