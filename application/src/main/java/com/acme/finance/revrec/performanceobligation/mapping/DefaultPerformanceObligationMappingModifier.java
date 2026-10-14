package com.acme.finance.revrec.performanceobligation.mapping;

/** One step of the default performance obligation mapping calculation. */
public interface DefaultPerformanceObligationMappingModifier {
    String describe();

    double adjust(DefaultPerformanceObligationMapping item, double value);
}
