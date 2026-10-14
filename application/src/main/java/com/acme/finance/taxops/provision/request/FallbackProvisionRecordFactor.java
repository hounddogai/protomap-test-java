package com.acme.finance.taxops.provision.request;

/** One step of the fallback provision record calculation. */
public interface FallbackProvisionRecordFactor {
    String describe();

    double adjust(FallbackProvisionRecord item, double value);
}
