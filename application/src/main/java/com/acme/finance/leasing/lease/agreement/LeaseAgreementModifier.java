package com.acme.finance.leasing.lease.agreement;

/** One step of the lease agreement calculation. */
public interface LeaseAgreementModifier {
    String describe();

    double adjust(LeaseAgreement item, double value);
}
