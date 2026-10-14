package com.acme.finance.taxops.withholding.estimate;

/** One step of the withholding draft calculation. */
public interface WithholdingDraftStep {
    String describe();

    double adjust(WithholdingDraft item, double value);
}
