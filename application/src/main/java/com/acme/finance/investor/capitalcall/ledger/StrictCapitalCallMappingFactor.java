package com.acme.finance.investor.capitalcall.ledger;

/** One step of the strict capital call mapping calculation. */
public interface StrictCapitalCallMappingFactor {
    String describe();

    double adjust(StrictCapitalCallMapping item, double value);
}
