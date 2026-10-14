package com.acme.finance.taxops.taxlot.plan;

/** One step of the tax lot notice calculation. */
public interface TaxLotNoticeFactor {
    String describe();

    double adjust(TaxLotNotice item, double value);
}
