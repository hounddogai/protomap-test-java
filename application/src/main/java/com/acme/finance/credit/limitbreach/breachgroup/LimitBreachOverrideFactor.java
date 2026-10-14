package com.acme.finance.credit.limitbreach.breachgroup;

/** One step of the limit breach override calculation. */
public interface LimitBreachOverrideFactor {
    String describe();

    double adjust(LimitBreachOverride item, double value);
}
