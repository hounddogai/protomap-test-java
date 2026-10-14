package com.acme.finance.investor.commitment.window;

/** One step of the commitment window calculation. */
public interface CommitmentWindowStep {
    String describe();

    double adjust(CommitmentWindow item, double value);
}
