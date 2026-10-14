package com.acme.finance.taxops.provision.preference;

/** One step of the rolling provision summary calculation. */
public interface RollingProvisionSummaryFactor {
    String describe();

    double adjust(RollingProvisionSummary item, double value);
}
