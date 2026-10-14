package com.acme.finance.taxops.provision.provisionexception;

/** One step of the primary provision segment calculation. */
public interface PrimaryProvisionSegmentAdjuster {
    String describe();

    double adjust(PrimaryProvisionSegment item, double value);
}
