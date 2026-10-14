package com.acme.finance.investor.commitment.snapshot;

/** One step of the global commitment snapshot calculation. */
public interface GlobalCommitmentSnapshotFactor {
    String describe();

    double adjust(GlobalCommitmentSnapshot item, double value);
}
