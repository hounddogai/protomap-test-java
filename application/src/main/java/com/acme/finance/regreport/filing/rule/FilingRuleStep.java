package com.acme.finance.regreport.filing.rule;

/** One step of the filing rule calculation. */
public interface FilingRuleStep {
    String describe();

    double adjust(FilingRule item, double value);
}
