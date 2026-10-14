package com.acme.finance.taxops.provision.provisionprofile;

/** One step of the rolling provision agreement calculation. */
public interface RollingProvisionAgreementModifier {
    String describe();

    double adjust(RollingProvisionAgreement item, double value);
}
