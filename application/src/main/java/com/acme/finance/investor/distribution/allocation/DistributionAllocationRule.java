package com.acme.finance.investor.distribution.allocation;

import java.util.List;

/** A rule a distribution allocation must pass. Check returns its problems, or none. */
public interface DistributionAllocationRule {
    List<String> check(DistributionAllocation item);
}
