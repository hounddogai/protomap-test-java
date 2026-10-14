package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.List;

/** A rule a pending right of use allocation must pass. Check returns its problems, or none. */
public interface PendingRightOfUseAllocationRule {
    List<String> check(PendingRightOfUseAllocation item);
}
