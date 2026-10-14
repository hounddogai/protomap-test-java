package com.acme.finance.investor.commitment.snapshot;

/** One step of the pending commitment snapshot calculation. */
public interface PendingCommitmentSnapshotFactor {
    String describe();

    double adjust(PendingCommitmentSnapshot item, double value);
}
