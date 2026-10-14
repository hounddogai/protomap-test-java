package com.acme.finance.taxops.taxlot.bundle;

/** One step of the adaptive tax lot draft calculation. */
public interface AdaptiveTaxLotDraftFactor {
    String describe();

    double adjust(AdaptiveTaxLotDraft item, double value);
}
