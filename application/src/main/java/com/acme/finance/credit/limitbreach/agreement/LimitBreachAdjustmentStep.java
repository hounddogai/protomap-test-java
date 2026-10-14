package com.acme.finance.credit.limitbreach.agreement;

/** One step of the limit breach adjustment calculation. */
public interface LimitBreachAdjustmentStep {
    String describe();

    double adjust(LimitBreachAdjustment item, double value);
}
