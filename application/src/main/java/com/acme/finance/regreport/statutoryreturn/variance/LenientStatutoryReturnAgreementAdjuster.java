package com.acme.finance.regreport.statutoryreturn.variance;

/** One step of the lenient statutory return agreement calculation. */
public interface LenientStatutoryReturnAgreementAdjuster {
    String describe();

    double adjust(LenientStatutoryReturnAgreement item, double value);
}
