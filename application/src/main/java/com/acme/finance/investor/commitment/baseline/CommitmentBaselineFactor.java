package com.acme.finance.investor.commitment.baseline;

/** One step of the commitment baseline calculation. */
public interface CommitmentBaselineFactor {
    String describe();

    double adjust(CommitmentBaseline item, double value);
}
