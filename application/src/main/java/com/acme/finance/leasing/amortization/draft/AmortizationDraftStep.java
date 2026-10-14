package com.acme.finance.leasing.amortization.draft;

/** One step of the amortization draft calculation. */
public interface AmortizationDraftStep {
    String describe();

    double adjust(AmortizationDraft item, double value);
}
