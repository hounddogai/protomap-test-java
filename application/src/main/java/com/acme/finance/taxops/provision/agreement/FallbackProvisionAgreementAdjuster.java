package com.acme.finance.taxops.provision.agreement;

/** One step of the fallback provision agreement calculation. */
public interface FallbackProvisionAgreementAdjuster {
    String describe();

    double adjust(FallbackProvisionAgreement item, double value);
}
