package com.acme.finance.investor.distribution.allocation;

import java.util.List;

/** A rule a rolling distribution variance must pass. Check returns its problems, or none. */
public interface RollingDistributionVarianceRule {
    List<String> check(RollingDistributionVariance item);
}
