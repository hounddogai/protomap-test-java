package com.acme.finance.investor.allocation.allocationitem;

import java.util.List;

/** A rule a allocation exception must pass. Check returns its problems, or none. */
public interface AllocationExceptionRule {
    List<String> check(AllocationException item);
}
