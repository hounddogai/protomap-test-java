package com.acme.finance.taxops.taxlot.exception;

/** One step of the tax lot draft calculation. */
public interface TaxLotDraftStep {
    String describe();

    double adjust(TaxLotDraft item, double value);
}
