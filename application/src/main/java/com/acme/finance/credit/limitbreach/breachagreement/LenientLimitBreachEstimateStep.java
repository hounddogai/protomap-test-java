package com.acme.finance.credit.limitbreach.breachagreement;

/** One step of the lenient limit breach estimate calculation. */
public interface LenientLimitBreachEstimateStep {
    String describe();

    double adjust(LenientLimitBreachEstimate item, double value);
}
