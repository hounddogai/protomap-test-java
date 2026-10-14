package com.acme.finance.investor.capitalcall.calltier;

/** One step of the capital call exception calculation. */
public interface CapitalCallExceptionStep {
    String describe();

    double adjust(CapitalCallException item, double value);
}
