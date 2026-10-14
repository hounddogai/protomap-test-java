package com.acme.finance.credit.limitbreach.metric;

/** One step of the limit breach entry calculation. */
public interface LimitBreachEntryAdjuster {
    String describe();

    double adjust(LimitBreachEntry item, double value);
}
