package com.acme.finance.investor.commitment.forecast;

/** One step of the commitment summary calculation. */
public interface CommitmentSummaryAdjuster {
    String describe();

    double adjust(CommitmentSummary item, double value);
}
