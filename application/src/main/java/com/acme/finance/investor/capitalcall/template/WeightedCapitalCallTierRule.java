package com.acme.finance.investor.capitalcall.template;

import java.util.List;

/** A rule a weighted capital call tier must pass. Check returns its problems, or none. */
public interface WeightedCapitalCallTierRule {
    List<String> check(WeightedCapitalCallTier item);
}
