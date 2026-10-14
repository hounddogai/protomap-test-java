package com.acme.finance.revrec.performanceobligation.obligationentry;

/** One step of the performance obligation exception calculation. */
public interface PerformanceObligationExceptionModifier {
    String describe();

    double adjust(PerformanceObligationException item, double value);
}
