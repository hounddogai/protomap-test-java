package com.acme.finance.taxops.provision.summary;

/** One step of the strict provision summary calculation. */
public interface StrictProvisionSummaryStep {
    String describe();

    double adjust(StrictProvisionSummary item, double value);
}
