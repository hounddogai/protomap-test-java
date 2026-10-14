package com.acme.finance.credit.covenant.metric;

/** One step of the covenant rule calculation. */
public interface CovenantRuleStep {
    String describe();

    double adjust(CovenantRule item, double value);
}
