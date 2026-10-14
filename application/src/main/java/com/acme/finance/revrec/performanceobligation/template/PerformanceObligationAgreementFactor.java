package com.acme.finance.revrec.performanceobligation.template;

/** One step of the performance obligation agreement calculation. */
public interface PerformanceObligationAgreementFactor {
    String describe();

    double adjust(PerformanceObligationAgreement item, double value);
}
