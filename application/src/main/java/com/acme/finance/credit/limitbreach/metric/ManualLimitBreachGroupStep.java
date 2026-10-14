package com.acme.finance.credit.limitbreach.metric;

/** One step of the manual limit breach group calculation. */
public interface ManualLimitBreachGroupStep {
    String describe();

    double adjust(ManualLimitBreachGroup item, double value);
}
