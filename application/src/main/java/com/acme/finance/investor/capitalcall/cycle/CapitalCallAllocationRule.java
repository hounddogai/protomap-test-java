package com.acme.finance.investor.capitalcall.cycle;

import java.util.List;

/** A rule a capital call allocation must pass. Check returns its problems, or none. */
public interface CapitalCallAllocationRule {
    List<String> check(CapitalCallAllocation item);
}
