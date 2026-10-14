package com.acme.finance.investor.capitalcall.policy;

/** One step of the capital call rollup calculation. */
public interface CapitalCallRollupStep {
    String describe();

    double adjust(CapitalCallRollup item, double value);
}
