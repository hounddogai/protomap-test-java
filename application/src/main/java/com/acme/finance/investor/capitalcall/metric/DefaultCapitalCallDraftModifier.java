package com.acme.finance.investor.capitalcall.metric;

/** One step of the default capital call draft calculation. */
public interface DefaultCapitalCallDraftModifier {
    String describe();

    double adjust(DefaultCapitalCallDraft item, double value);
}
