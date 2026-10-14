package com.acme.finance.leasing.lease.rule;

import java.util.List;

/** A rule a lease budget must pass. Check returns its problems, or none. */
public interface LeaseBudgetRule {
    List<String> check(LeaseBudget item);
}
