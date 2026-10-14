package com.acme.finance.credit.creditline.profile;

/** One step of the fallback credit line profile calculation. */
public interface FallbackCreditLineProfileAdjuster {
    String describe();

    double adjust(FallbackCreditLineProfile item, double value);
}
