package com.acme.finance.taxops.taxlot.tier;

/** One step of the tax lot agreement calculation. */
public interface TaxLotAgreementFactor {
    String describe();

    double adjust(TaxLotAgreement item, double value);
}
