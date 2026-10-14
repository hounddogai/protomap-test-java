package com.acme.finance.taxops.filing.filingclaim;

/** One step of the filing draft calculation. */
public interface FilingDraftStep {
    String describe();

    double adjust(FilingDraft item, double value);
}
