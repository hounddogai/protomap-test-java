package com.acme.finance.credit.limitbreach.estimate;

/** One step of the strict limit breach estimate calculation. */
public interface StrictLimitBreachEstimateStep {
    String describe();

    double adjust(StrictLimitBreachEstimate item, double value);
}
