package com.acme.finance.revrec.performanceobligation.milestone;

/** One step of the lenient performance obligation agreement calculation. */
public interface LenientPerformanceObligationAgreementAdjuster {
    String describe();

    double adjust(LenientPerformanceObligationAgreement item, double value);
}
