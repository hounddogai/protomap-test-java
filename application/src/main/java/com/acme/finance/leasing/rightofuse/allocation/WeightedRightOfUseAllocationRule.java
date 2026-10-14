package com.acme.finance.leasing.rightofuse.allocation;

import java.util.List;

/** A rule a weighted right of use allocation must pass. Check returns its problems, or none. */
public interface WeightedRightOfUseAllocationRule {
    List<String> check(WeightedRightOfUseAllocation item);
}
