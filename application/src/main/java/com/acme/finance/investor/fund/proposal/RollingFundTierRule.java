package com.acme.finance.investor.fund.proposal;

import java.util.List;

/** A rule a rolling fund tier must pass. Check returns its problems, or none. */
public interface RollingFundTierRule {
    List<String> check(RollingFundTier item);
}
