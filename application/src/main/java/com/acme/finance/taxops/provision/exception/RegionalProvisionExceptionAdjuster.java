package com.acme.finance.taxops.provision.exception;

/** One step of the regional provision exception calculation. */
public interface RegionalProvisionExceptionAdjuster {
    String describe();

    double adjust(RegionalProvisionException item, double value);
}
