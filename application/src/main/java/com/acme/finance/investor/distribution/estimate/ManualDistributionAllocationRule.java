package com.acme.finance.investor.distribution.estimate;

import java.util.List;

/** A rule a manual distribution allocation must pass. Check returns its problems, or none. */
public interface ManualDistributionAllocationRule {
    List<String> check(ManualDistributionAllocation item);
}
