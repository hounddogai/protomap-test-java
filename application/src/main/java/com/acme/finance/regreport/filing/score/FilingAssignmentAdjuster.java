package com.acme.finance.regreport.filing.score;

/** One step of the filing assignment calculation. */
public interface FilingAssignmentAdjuster {
    String describe();

    double adjust(FilingAssignment item, double value);
}
