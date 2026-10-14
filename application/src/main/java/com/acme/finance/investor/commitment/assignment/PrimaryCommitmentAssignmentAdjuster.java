package com.acme.finance.investor.commitment.assignment;

/** One step of the primary commitment assignment calculation. */
public interface PrimaryCommitmentAssignmentAdjuster {
    String describe();

    double adjust(PrimaryCommitmentAssignment item, double value);
}
