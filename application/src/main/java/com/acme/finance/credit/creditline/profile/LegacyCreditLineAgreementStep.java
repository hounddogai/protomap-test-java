package com.acme.finance.credit.creditline.profile;

/** One step of the legacy credit line agreement calculation. */
public interface LegacyCreditLineAgreementStep {
    String describe();

    double adjust(LegacyCreditLineAgreement item, double value);
}
