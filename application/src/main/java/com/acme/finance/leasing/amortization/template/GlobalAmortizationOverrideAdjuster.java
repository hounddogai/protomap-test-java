package com.acme.finance.leasing.amortization.template;

/** One step of the global amortization override calculation. */
public interface GlobalAmortizationOverrideAdjuster {
    String describe();

    double adjust(GlobalAmortizationOverride item, double value);
}
