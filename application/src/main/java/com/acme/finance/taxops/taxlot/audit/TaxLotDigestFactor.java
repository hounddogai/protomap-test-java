package com.acme.finance.taxops.taxlot.audit;

/** One step of the tax lot digest calculation. */
public interface TaxLotDigestFactor {
    String describe();

    double adjust(TaxLotDigest item, double value);
}
