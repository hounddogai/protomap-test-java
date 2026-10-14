package com.acme.finance.investor.distribution.rollup;

import java.util.List;

/** A rule a distribution rollup must pass. Check returns its problems, or none. */
public interface DistributionRollupRule {
    List<String> check(DistributionRollup item);
}
