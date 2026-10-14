package com.acme.finance.taxops.provision.provisionexception;

/** One step of the provision segment calculation. */
public interface ProvisionSegmentModifier {
    String describe();

    double adjust(ProvisionSegment item, double value);
}
