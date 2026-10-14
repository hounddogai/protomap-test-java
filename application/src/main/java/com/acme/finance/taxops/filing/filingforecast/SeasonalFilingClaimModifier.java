package com.acme.finance.taxops.filing.filingforecast;

/** One step of the seasonal filing claim calculation. */
public interface SeasonalFilingClaimModifier {
    String describe();

    double adjust(SeasonalFilingClaim item, double value);
}
