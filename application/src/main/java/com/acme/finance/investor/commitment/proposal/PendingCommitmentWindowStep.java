package com.acme.finance.investor.commitment.proposal;

/** One step of the pending commitment window calculation. */
public interface PendingCommitmentWindowStep {
    String describe();

    double adjust(PendingCommitmentWindow item, double value);
}
