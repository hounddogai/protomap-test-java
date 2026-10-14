package com.acme.finance.investor.distribution.mapping;

import java.util.List;

/** A rule a strict distribution summary must pass. Check returns its problems, or none. */
public interface StrictDistributionSummaryRule {
    List<String> check(StrictDistributionSummary item);
}
