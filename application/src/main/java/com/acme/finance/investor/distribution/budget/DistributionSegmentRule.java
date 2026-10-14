package com.acme.finance.investor.distribution.budget;

import java.util.List;

/** A rule a distribution segment must pass. Check returns its problems, or none. */
public interface DistributionSegmentRule {
    List<String> check(DistributionSegment item);
}
