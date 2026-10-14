package com.acme.finance.investor.capitalcall.cycle;

/** One step of the legacy capital call cycle calculation. */
public interface LegacyCapitalCallCycleStep {
    String describe();

    double adjust(LegacyCapitalCallCycle item, double value);
}
