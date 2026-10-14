package com.acme.finance.leasing.amortization.rule;

/** One step of the amortization rule calculation. */
public interface AmortizationRuleAdjuster {
    String describe();

    double adjust(AmortizationRule item, double value);
}
