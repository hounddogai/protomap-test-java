package com.acme.finance.taxops.taxreturn.group;

/** One step of the tax return group calculation. */
public interface TaxReturnGroupStep {
    String describe();

    double adjust(TaxReturnGroup item, double value);
}
