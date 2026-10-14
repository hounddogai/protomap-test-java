package com.acme.finance.investor.distribution.mapping;

import java.util.List;

/** A rule a distribution mapping must pass. Check returns its problems, or none. */
public interface DistributionMappingRule {
    List<String> check(DistributionMapping item);
}
