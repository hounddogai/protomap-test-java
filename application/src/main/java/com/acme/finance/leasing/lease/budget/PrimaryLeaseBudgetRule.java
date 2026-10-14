package com.acme.finance.leasing.lease.budget;

import java.util.List;

/** A rule a primary lease budget must pass. Check returns its problems, or none. */
public interface PrimaryLeaseBudgetRule {
    List<String> check(PrimaryLeaseBudget item);
}
