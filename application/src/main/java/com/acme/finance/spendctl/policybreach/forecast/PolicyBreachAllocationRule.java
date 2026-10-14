package com.acme.finance.spendctl.policybreach.forecast;

import java.util.List;

/** A rule a policy breach allocation must pass. Check returns its problems, or none. */
public interface PolicyBreachAllocationRule {
    List<String> check(PolicyBreachAllocation item);
}
