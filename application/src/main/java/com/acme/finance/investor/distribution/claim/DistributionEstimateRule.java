package com.acme.finance.investor.distribution.claim;

import java.util.List;

/** A rule a distribution estimate must pass. Check returns its problems, or none. */
public interface DistributionEstimateRule {
    List<String> check(DistributionEstimate item);
}
