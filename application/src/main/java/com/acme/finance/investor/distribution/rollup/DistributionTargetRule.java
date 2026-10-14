package com.acme.finance.investor.distribution.rollup;

import java.util.List;

/** A rule a distribution target must pass. Check returns its problems, or none. */
public interface DistributionTargetRule {
    List<String> check(DistributionTarget item);
}
