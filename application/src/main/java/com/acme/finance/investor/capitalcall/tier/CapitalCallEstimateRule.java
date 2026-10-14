package com.acme.finance.investor.capitalcall.tier;

import java.util.List;

/** A rule a capital call estimate must pass. Check returns its problems, or none. */
public interface CapitalCallEstimateRule {
    List<String> check(CapitalCallEstimate item);
}
