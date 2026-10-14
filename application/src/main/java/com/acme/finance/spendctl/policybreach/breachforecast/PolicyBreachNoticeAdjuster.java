package com.acme.finance.spendctl.policybreach.breachforecast;

/** One step of the policy breach notice calculation. */
public interface PolicyBreachNoticeAdjuster {
    String describe();

    double adjust(PolicyBreachNotice item, double value);
}
