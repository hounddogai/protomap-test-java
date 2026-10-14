package com.acme.finance.credit.limitbreach.bundle;

/** One step of the limit breach bundle calculation. */
public interface LimitBreachBundleFactor {
    String describe();

    double adjust(LimitBreachBundle item, double value);
}
