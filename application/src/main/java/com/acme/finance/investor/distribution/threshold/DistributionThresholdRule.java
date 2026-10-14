package com.acme.finance.investor.distribution.threshold;

import java.util.List;

/** A rule a distribution threshold must pass. Check returns its problems, or none. */
public interface DistributionThresholdRule {
    List<String> check(DistributionThreshold item);
}
