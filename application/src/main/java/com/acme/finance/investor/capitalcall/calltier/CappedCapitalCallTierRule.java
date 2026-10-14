package com.acme.finance.investor.capitalcall.calltier;

import java.util.List;

/** A rule a capped capital call tier must pass. Check returns its problems, or none. */
public interface CappedCapitalCallTierRule {
    List<String> check(CappedCapitalCallTier item);
}
