package com.acme.finance.taxops.taxlot.review;

/** One step of the tax lot template calculation. */
public interface TaxLotTemplateFactor {
    String describe();

    double adjust(TaxLotTemplate item, double value);
}
