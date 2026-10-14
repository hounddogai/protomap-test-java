package com.acme.finance.closeops.periodclose.allocation;

import java.util.List;

/** A rule a weighted period close allocation must pass. Check returns its problems, or none. */
public interface WeightedPeriodCloseAllocationRule {
    List<String> check(WeightedPeriodCloseAllocation item);
}
