package com.acme.finance.taxops.taxreturn.recorditem;

/** One step of the tax return draft calculation. */
public interface TaxReturnDraftModifier {
    String describe();

    double adjust(TaxReturnDraft item, double value);
}
