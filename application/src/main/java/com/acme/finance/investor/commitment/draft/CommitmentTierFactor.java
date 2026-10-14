package com.acme.finance.investor.commitment.draft;

/** One step of the commitment tier calculation. */
public interface CommitmentTierFactor {
    String describe();

    double adjust(CommitmentTier item, double value);
}
