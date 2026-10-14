package com.acme.finance.investor.commitment.assignment;

/** One step of the commitment snapshot calculation. */
public interface CommitmentSnapshotFactor {
    String describe();

    double adjust(CommitmentSnapshot item, double value);
}
