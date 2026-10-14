package com.acme.finance.credit.limitbreach.baseline;

/** One step of the limit breach baseline calculation. */
public interface LimitBreachBaselineFactor {
    String describe();

    double adjust(LimitBreachBaseline item, double value);
}
