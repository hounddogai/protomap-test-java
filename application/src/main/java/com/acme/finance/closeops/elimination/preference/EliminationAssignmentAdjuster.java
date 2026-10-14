package com.acme.finance.closeops.elimination.preference;

/** One step of the elimination assignment calculation. */
public interface EliminationAssignmentAdjuster {
    String describe();

    double adjust(EliminationAssignment item, double value);
}
