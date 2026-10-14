package com.acme.finance.taxops.taxreturn.template;

/** One step of the tax return override calculation. */
public interface TaxReturnOverrideStep {
    String describe();

    double adjust(TaxReturnOverride item, double value);
}
