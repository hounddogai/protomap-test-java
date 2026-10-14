package com.acme.finance.investor.distribution.adjustment;

import java.util.List;

/** A rule a distribution bundle must pass. Check returns its problems, or none. */
public interface DistributionBundleRule {
    List<String> check(DistributionBundle item);
}
