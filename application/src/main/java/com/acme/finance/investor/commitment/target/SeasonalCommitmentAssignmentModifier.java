package com.acme.finance.investor.commitment.target;

/** One step of the seasonal commitment assignment calculation. */
public interface SeasonalCommitmentAssignmentModifier {
    String describe();

    double adjust(SeasonalCommitmentAssignment item, double value);
}
