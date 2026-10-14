package com.acme.finance.taxops.taxreturn.returngroup;

/** One step of the regional tax return profile calculation. */
public interface RegionalTaxReturnProfileFactor {
    String describe();

    double adjust(RegionalTaxReturnProfile item, double value);
}
