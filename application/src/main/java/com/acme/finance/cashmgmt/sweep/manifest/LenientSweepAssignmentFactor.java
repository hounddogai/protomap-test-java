package com.acme.finance.cashmgmt.sweep.manifest;

/** One step of the lenient sweep assignment calculation. */
public interface LenientSweepAssignmentFactor {
    String describe();

    double adjust(LenientSweepAssignment item, double value);
}
