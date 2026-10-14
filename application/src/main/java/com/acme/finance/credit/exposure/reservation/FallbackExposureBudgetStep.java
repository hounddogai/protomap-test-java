package com.acme.finance.credit.exposure.reservation;

/** One step of the fallback exposure budget calculation. */
public interface FallbackExposureBudgetStep {
    String describe();

    double adjust(FallbackExposureBudget item, double value);
}
