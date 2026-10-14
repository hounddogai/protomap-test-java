package com.acme.finance.investor.capitalcall.policy;

/** One step of the capital call bundle calculation. */
public interface CapitalCallBundleStep {
    String describe();

    double adjust(CapitalCallBundle item, double value);
}
