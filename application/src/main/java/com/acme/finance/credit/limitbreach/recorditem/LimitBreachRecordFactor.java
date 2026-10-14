package com.acme.finance.credit.limitbreach.recorditem;

/** One step of the limit breach record calculation. */
public interface LimitBreachRecordFactor {
    String describe();

    double adjust(LimitBreachRecord item, double value);
}
