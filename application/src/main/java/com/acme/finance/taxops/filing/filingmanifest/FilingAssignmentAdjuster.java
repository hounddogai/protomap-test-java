package com.acme.finance.taxops.filing.filingmanifest;

/** One step of the filing assignment calculation. */
public interface FilingAssignmentAdjuster {
    String describe();

    double adjust(FilingAssignment item, double value);
}
