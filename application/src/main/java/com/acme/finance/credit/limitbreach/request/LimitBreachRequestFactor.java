package com.acme.finance.credit.limitbreach.request;

/** One step of the limit breach request calculation. */
public interface LimitBreachRequestFactor {
    String describe();

    double adjust(LimitBreachRequest item, double value);
}
