package com.acme.finance.taxops.filing.filingforecast;

import java.util.List;

/** A rule a seasonal filing claim must pass. Check returns its problems, or none. */
public interface SeasonalFilingClaimRule {
    List<String> check(SeasonalFilingClaim item);
}
