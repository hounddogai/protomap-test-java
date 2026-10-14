package com.acme.finance.leasing.rightofuse.assignment;

/** One step of the manual right of use assignment calculation. */
public interface ManualRightOfUseAssignmentFactor {
    String describe();

    double adjust(ManualRightOfUseAssignment item, double value);
}
