package com.acme.finance.investor.allocation.item;

import java.util.List;

/** A rule a allocation rule must pass. Check returns its problems, or none. */
public interface AllocationRuleRule {
    List<String> check(AllocationRule item);
}
