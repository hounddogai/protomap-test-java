package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.List;

/** A rule a cash position allocation must pass. Check returns its problems, or none. */
public interface CashPositionAllocationRule {
    List<String> check(CashPositionAllocation item);
}
