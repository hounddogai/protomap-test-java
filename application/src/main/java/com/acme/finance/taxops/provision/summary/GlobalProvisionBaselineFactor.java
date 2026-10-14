package com.acme.finance.taxops.provision.summary;

/** One step of the global provision baseline calculation. */
public interface GlobalProvisionBaselineFactor {
    String describe();

    double adjust(GlobalProvisionBaseline item, double value);
}
