package com.acme.finance.fpna.variance.template;

/** One step of the regional variance agreement calculation. */
public interface RegionalVarianceAgreementStep {
    String describe();

    double adjust(RegionalVarianceAgreement item, double value);
}
