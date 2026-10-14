package com.acme.finance.leasing.amortization.policy;

/** One step of the primary amortization cycle calculation. */
public interface PrimaryAmortizationCycleFactor {
    String describe();

    double adjust(PrimaryAmortizationCycle item, double value);
}
