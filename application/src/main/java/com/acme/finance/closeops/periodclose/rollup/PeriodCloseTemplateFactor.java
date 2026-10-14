package com.acme.finance.closeops.periodclose.rollup;

/** One step of the period close template calculation. */
public interface PeriodCloseTemplateFactor {
    String describe();

    double adjust(PeriodCloseTemplate item, double value);
}
