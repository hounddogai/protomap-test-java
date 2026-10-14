package com.acme.finance.taxops.nexus.recorditem;

/** One step of the manual nexus record calculation. */
public interface ManualNexusRecordStep {
    String describe();

    double adjust(ManualNexusRecord item, double value);
}
