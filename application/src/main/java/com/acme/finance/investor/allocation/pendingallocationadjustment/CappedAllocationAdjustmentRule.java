package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.List;

/** A rule a capped allocation adjustment must pass. Check returns its problems, or none. */
public interface CappedAllocationAdjustmentRule {
    List<String> check(CappedAllocationAdjustment item);
}
