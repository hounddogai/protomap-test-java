package com.acme.finance.revrec.performanceobligation.template;

/** One step of the performance obligation template calculation. */
public interface PerformanceObligationTemplateAdjuster {
    String describe();

    double adjust(PerformanceObligationTemplate item, double value);
}
