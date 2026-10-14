package com.acme.finance.investor.distribution.rollup;

import java.util.List;

/** A rule a distribution profile must pass. Check returns its problems, or none. */
public interface DistributionProfileRule {
    List<String> check(DistributionProfile item);
}
