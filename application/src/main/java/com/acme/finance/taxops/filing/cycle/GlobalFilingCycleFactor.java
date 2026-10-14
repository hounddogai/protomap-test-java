package com.acme.finance.taxops.filing.cycle;

/** One step of the global filing cycle calculation. */
public interface GlobalFilingCycleFactor {
    String describe();

    double adjust(GlobalFilingCycle item, double value);
}
