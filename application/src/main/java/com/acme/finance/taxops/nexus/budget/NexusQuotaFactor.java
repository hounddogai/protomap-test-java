package com.acme.finance.taxops.nexus.budget;

/** One step of the nexus quota calculation. */
public interface NexusQuotaFactor {
    String describe();

    double adjust(NexusQuota item, double value);
}
