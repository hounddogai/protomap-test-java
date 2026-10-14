package com.acme.finance.investor.fund.mapping;

import java.util.List;

/** A rule a fund tier must pass. Check returns its problems, or none. */
public interface FundTierRule {
    List<String> check(FundTier item);
}
