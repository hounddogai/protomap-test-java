package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;

/** A rule a legacy distribution estimate must pass. Check returns its problems, or none. */
public interface LegacyDistributionEstimateRule {
    List<String> check(LegacyDistributionEstimate item);
}
