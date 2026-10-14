package com.acme.finance.cashmgmt.cashposition.draft;

/** One step of the cash position draft calculation. */
public interface CashPositionDraftModifier {
    String describe();

    double adjust(CashPositionDraft item, double value);
}
