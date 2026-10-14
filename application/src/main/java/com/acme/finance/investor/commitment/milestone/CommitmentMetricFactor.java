package com.acme.finance.investor.commitment.milestone;

/** One step of the commitment metric calculation. */
public interface CommitmentMetricFactor {
    String describe();

    double adjust(CommitmentMetric item, double value);
}
