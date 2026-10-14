package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** One step of the capped performance obligation tier calculation. */
public interface CappedPerformanceObligationTierModifier {
    String describe();

    double adjust(CappedPerformanceObligationTier item, double value);
}
