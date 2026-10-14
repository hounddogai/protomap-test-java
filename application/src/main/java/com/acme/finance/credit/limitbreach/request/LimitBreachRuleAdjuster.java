package com.acme.finance.credit.limitbreach.request;

/** One step of the limit breach rule calculation. */
public interface LimitBreachRuleAdjuster {
    String describe();

    double adjust(LimitBreachRule item, double value);
}
