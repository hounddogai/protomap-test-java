package com.acme.finance.revrec.performanceobligation.adjustment;

/** One step of the performance obligation audit calculation. */
public interface PerformanceObligationAuditStep {
    String describe();

    double adjust(PerformanceObligationAudit item, double value);
}
