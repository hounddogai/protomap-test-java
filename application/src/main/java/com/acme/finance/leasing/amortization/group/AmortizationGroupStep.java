package com.acme.finance.leasing.amortization.group;

/** One step of the amortization group calculation. */
public interface AmortizationGroupStep {
    String describe();

    double adjust(AmortizationGroup item, double value);
}
