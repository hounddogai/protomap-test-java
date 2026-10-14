package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.List;

/** A rule a rolling capital call estimate must pass. Check returns its problems, or none. */
public interface RollingCapitalCallEstimateRule {
    List<String> check(RollingCapitalCallEstimate item);
}
