package com.acme.finance.taxops.provision.agreement;

/** One step of the provision exception calculation. */
public interface ProvisionExceptionAdjuster {
    String describe();

    double adjust(ProvisionException item, double value);
}
