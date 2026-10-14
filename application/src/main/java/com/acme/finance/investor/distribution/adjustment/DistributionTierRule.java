package com.acme.finance.investor.distribution.adjustment;

import java.util.List;

/** A rule a distribution tier must pass. Check returns its problems, or none. */
public interface DistributionTierRule {
    List<String> check(DistributionTier item);
}
