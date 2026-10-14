package com.acme.finance.closeops.accrual.draft;

/** One step of the accrual draft calculation. */
public interface AccrualDraftAdjuster {
    String describe();

    double adjust(AccrualDraft item, double value);
}
