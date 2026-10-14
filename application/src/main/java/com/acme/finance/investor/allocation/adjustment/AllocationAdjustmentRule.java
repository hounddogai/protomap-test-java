package com.acme.finance.investor.allocation.adjustment;

import java.util.List;

/** A rule a allocation adjustment must pass. Check returns its problems, or none. */
public interface AllocationAdjustmentRule {
    List<String> check(AllocationAdjustment item);
}
