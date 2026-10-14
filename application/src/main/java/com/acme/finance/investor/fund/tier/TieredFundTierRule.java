package com.acme.finance.investor.fund.tier;

import java.util.List;

/** A rule a tiered fund tier must pass. Check returns its problems, or none. */
public interface TieredFundTierRule {
    List<String> check(TieredFundTier item);
}
