package com.acme.finance.taxops.provision.recorditem;

/** One step of the provision summary calculation. */
public interface ProvisionSummaryAdjuster {
    String describe();

    double adjust(ProvisionSummary item, double value);
}
