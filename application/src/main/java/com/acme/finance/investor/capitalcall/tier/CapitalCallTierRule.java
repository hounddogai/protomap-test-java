package com.acme.finance.investor.capitalcall.tier;

import java.util.List;

/** A rule a capital call tier must pass. Check returns its problems, or none. */
public interface CapitalCallTierRule {
    List<String> check(CapitalCallTier item);
}
