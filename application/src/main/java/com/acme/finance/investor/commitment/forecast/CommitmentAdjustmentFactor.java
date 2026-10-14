package com.acme.finance.investor.commitment.forecast;

/** One step of the commitment adjustment calculation. */
public interface CommitmentAdjustmentFactor {
    String describe();

    double adjust(CommitmentAdjustment item, double value);
}
