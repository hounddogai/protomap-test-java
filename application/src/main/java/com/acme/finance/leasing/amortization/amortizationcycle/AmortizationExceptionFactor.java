package com.acme.finance.leasing.amortization.amortizationcycle;

/** One step of the amortization exception calculation. */
public interface AmortizationExceptionFactor {
    String describe();

    double adjust(AmortizationException item, double value);
}
