package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;

/** A rule a regional capital call estimate must pass. Check returns its problems, or none. */
public interface RegionalCapitalCallEstimateRule {
    List<String> check(RegionalCapitalCallEstimate item);
}
