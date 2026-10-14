package com.acme.finance.investor.distribution.variance;

import java.util.List;

/** A rule a distribution variance must pass. Check returns its problems, or none. */
public interface DistributionVarianceRule {
    List<String> check(DistributionVariance item);
}
