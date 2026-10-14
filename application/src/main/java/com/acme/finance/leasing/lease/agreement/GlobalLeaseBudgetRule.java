package com.acme.finance.leasing.lease.agreement;

import java.util.List;

/** A rule a global lease budget must pass. Check returns its problems, or none. */
public interface GlobalLeaseBudgetRule {
    List<String> check(GlobalLeaseBudget item);
}
