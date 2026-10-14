package com.acme.finance.investor.capitalcall.manifest;

/** One step of the capital call target calculation. */
public interface CapitalCallTargetFactor {
    String describe();

    double adjust(CapitalCallTarget item, double value);
}
