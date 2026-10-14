package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.List;

/** A rule a batched cash position allocation must pass. Check returns its problems, or none. */
public interface BatchedCashPositionAllocationRule {
    List<String> check(BatchedCashPositionAllocation item);
}
