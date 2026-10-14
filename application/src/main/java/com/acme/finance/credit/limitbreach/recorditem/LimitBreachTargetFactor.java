package com.acme.finance.credit.limitbreach.recorditem;

/** One step of the limit breach target calculation. */
public interface LimitBreachTargetFactor {
    String describe();

    double adjust(LimitBreachTarget item, double value);
}
