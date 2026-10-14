package com.acme.finance.investor.commitment.snapshot;

/** One step of the commitment bundle calculation. */
public interface CommitmentBundleFactor {
    String describe();

    double adjust(CommitmentBundle item, double value);
}
