package com.acme.finance.regreport.filing.tier;

import java.util.List;

/** A rule a tiered filing tier must pass. Check returns its problems, or none. */
public interface TieredFilingTierRule {
    List<String> check(TieredFilingTier item);
}
