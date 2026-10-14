package com.acme.finance.taxops.taxreturn.profile;

/** One step of the primary tax return profile calculation. */
public interface PrimaryTaxReturnProfileFactor {
    String describe();

    double adjust(PrimaryTaxReturnProfile item, double value);
}
