package com.acme.finance.investor.capitalcall.manifest;

/** One step of the pending capital call draft calculation. */
public interface PendingCapitalCallDraftAdjuster {
    String describe();

    double adjust(PendingCapitalCallDraft item, double value);
}
