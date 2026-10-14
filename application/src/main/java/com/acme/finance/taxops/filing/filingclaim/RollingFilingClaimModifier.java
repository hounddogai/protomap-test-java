package com.acme.finance.taxops.filing.filingclaim;

/** One step of the rolling filing claim calculation. */
public interface RollingFilingClaimModifier {
    String describe();

    double adjust(RollingFilingClaim item, double value);
}
