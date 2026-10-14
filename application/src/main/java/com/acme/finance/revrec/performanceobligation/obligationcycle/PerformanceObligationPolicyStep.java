package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** One step of the performance obligation policy calculation. */
public interface PerformanceObligationPolicyStep {
    String describe();

    double adjust(PerformanceObligationPolicy item, double value);
}
