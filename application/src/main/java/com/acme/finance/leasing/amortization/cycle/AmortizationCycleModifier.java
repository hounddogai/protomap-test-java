package com.acme.finance.leasing.amortization.cycle;

/** One step of the amortization cycle calculation. */
public interface AmortizationCycleModifier {
    String describe();

    double adjust(AmortizationCycle item, double value);
}
