package com.acme.finance.investor.capitalcall.tier;

/** One step of the capital call mapping calculation. */
public interface CapitalCallMappingFactor {
    String describe();

    double adjust(CapitalCallMapping item, double value);
}
