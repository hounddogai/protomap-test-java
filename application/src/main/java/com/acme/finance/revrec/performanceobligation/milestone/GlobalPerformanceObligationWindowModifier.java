package com.acme.finance.revrec.performanceobligation.milestone;

/** One step of the global performance obligation window calculation. */
public interface GlobalPerformanceObligationWindowModifier {
    String describe();

    double adjust(GlobalPerformanceObligationWindow item, double value);
}
