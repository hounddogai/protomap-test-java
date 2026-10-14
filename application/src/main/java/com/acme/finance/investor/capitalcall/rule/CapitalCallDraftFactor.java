package com.acme.finance.investor.capitalcall.rule;

/** One step of the capital call draft calculation. */
public interface CapitalCallDraftFactor {
    String describe();

    double adjust(CapitalCallDraft item, double value);
}
