package com.acme.finance.leasing.amortization.amortizationcycle;

/** One step of the default amortization cycle calculation. */
public interface DefaultAmortizationCycleStep {
    String describe();

    double adjust(DefaultAmortizationCycle item, double value);
}
