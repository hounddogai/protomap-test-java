package com.acme.finance.investor.distribution.batch;

import java.util.List;

/** A rule a rolling distribution threshold must pass. Check returns its problems, or none. */
public interface RollingDistributionThresholdRule {
    List<String> check(RollingDistributionThreshold item);
}
