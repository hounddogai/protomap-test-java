package com.acme.finance.credit.creditline.target;

/** One step of the fallback credit line agreement calculation. */
public interface FallbackCreditLineAgreementAdjuster {
    String describe();

    double adjust(FallbackCreditLineAgreement item, double value);
}
