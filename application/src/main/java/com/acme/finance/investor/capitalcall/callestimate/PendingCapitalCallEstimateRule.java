package com.acme.finance.investor.capitalcall.callestimate;

import java.util.List;

/** A rule a pending capital call estimate must pass. Check returns its problems, or none. */
public interface PendingCapitalCallEstimateRule {
    List<String> check(PendingCapitalCallEstimate item);
}
