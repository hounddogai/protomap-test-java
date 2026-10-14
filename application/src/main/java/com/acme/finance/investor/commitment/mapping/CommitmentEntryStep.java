package com.acme.finance.investor.commitment.mapping;

/** One step of the commitment entry calculation. */
public interface CommitmentEntryStep {
    String describe();

    double adjust(CommitmentEntry item, double value);
}
