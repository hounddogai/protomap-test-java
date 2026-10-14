package com.acme.finance.closeops.accrual.window;

import java.util.List;

/** A rule a accrual allocation must pass. Check returns its problems, or none. */
public interface AccrualAllocationRule {
    List<String> check(AccrualAllocation item);
}
