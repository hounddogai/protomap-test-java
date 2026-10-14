package com.acme.finance.investor.distribution.variance;

import java.util.List;

/** A rule a distribution summary must pass. Check returns its problems, or none. */
public interface DistributionSummaryRule {
    List<String> check(DistributionSummary item);
}
