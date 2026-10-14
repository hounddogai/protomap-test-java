package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.List;

/** A rule a primary allocation adjustment must pass. Check returns its problems, or none. */
public interface PrimaryAllocationAdjustmentRule {
    List<String> check(PrimaryAllocationAdjustment item);
}
