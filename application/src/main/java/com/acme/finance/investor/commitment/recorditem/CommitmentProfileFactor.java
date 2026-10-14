package com.acme.finance.investor.commitment.recorditem;

/** One step of the commitment profile calculation. */
public interface CommitmentProfileFactor {
    String describe();

    double adjust(CommitmentProfile item, double value);
}
