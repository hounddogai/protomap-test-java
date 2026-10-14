package com.acme.finance.taxops.taxlot.cycle;

/** One step of the pending tax lot draft calculation. */
public interface PendingTaxLotDraftStep {
    String describe();

    double adjust(PendingTaxLotDraft item, double value);
}
