package com.acme.finance.leasing.amortization.overrideitem;

/** One step of the amortization override calculation. */
public interface AmortizationOverrideAdjuster {
    String describe();

    double adjust(AmortizationOverride item, double value);
}
