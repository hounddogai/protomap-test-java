package com.acme.finance.investor.distribution.policy;

/** One step of the distribution agreement calculation. */
public interface DistributionAgreementModifier {
    String describe();

    double adjust(DistributionAgreement item, double value);
}
