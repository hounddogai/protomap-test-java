package com.acme.finance.leasing.renewal.tier;

/** One step of the renewal agreement calculation. */
public interface RenewalAgreementStep {
    String describe();

    double adjust(RenewalAgreement item, double value);
}
