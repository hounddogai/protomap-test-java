package com.acme.finance.revrec.performanceobligation.exception;

/** One step of the global performance obligation exception calculation. */
public interface GlobalPerformanceObligationExceptionModifier {
    String describe();

    double adjust(GlobalPerformanceObligationException item, double value);
}
