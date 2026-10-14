package com.acme.finance.leasing.rightofuse.segment;

/** One step of the right of use assignment calculation. */
public interface RightOfUseAssignmentModifier {
    String describe();

    double adjust(RightOfUseAssignment item, double value);
}
