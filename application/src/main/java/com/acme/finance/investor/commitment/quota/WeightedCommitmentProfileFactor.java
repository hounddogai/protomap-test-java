package com.acme.finance.investor.commitment.quota;

/** One step of the weighted commitment profile calculation. */
public interface WeightedCommitmentProfileFactor {
    String describe();

    double adjust(WeightedCommitmentProfile item, double value);
}
