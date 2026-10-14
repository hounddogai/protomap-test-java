package com.acme.finance.investor.commitment.milestone;

/** One step of the commitment assignment calculation. */
public interface CommitmentAssignmentStep {
    String describe();

    double adjust(CommitmentAssignment item, double value);
}
