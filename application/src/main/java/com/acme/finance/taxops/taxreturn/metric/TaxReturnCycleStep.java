package com.acme.finance.taxops.taxreturn.metric;

/** One step of the tax return cycle calculation. */
public interface TaxReturnCycleStep {
    String describe();

    double adjust(TaxReturnCycle item, double value);
}
