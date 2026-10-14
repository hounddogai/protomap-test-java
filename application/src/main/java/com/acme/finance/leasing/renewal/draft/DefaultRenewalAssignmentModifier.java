package com.acme.finance.leasing.renewal.draft;

/** One step of the default renewal assignment calculation. */
public interface DefaultRenewalAssignmentModifier {
    String describe();

    double adjust(DefaultRenewalAssignment item, double value);
}
