package com.acme.finance.regreport.statutoryreturn.variance;

/** One step of the statutory return rule calculation. */
public interface StatutoryReturnRuleStep {
    String describe();

    double adjust(StatutoryReturnRule item, double value);
}
