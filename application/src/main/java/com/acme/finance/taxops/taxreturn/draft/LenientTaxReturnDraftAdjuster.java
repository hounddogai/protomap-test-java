package com.acme.finance.taxops.taxreturn.draft;

/** One step of the lenient tax return draft calculation. */
public interface LenientTaxReturnDraftAdjuster {
    String describe();

    double adjust(LenientTaxReturnDraft item, double value);
}
