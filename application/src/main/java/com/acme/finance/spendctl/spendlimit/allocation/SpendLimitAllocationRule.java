package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.List;

/** A rule a spend limit allocation must pass. Check returns its problems, or none. */
public interface SpendLimitAllocationRule {
    List<String> check(SpendLimitAllocation item);
}
