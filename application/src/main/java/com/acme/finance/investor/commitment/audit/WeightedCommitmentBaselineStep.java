package com.acme.finance.investor.commitment.audit;

/** One step of the weighted commitment baseline calculation. */
public interface WeightedCommitmentBaselineStep {
    String describe();

    double adjust(WeightedCommitmentBaseline item, double value);
}
