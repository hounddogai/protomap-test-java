package com.acme.finance.taxops.taxlot.rollup;

/** One step of the default tax lot draft calculation. */
public interface DefaultTaxLotDraftModifier {
    String describe();

    double adjust(DefaultTaxLotDraft item, double value);
}
