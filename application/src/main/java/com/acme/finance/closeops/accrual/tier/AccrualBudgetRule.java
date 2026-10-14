package com.acme.finance.closeops.accrual.tier;

import java.util.List;

/** A rule a accrual budget must pass. Check returns its problems, or none. */
public interface AccrualBudgetRule {
    List<String> check(AccrualBudget item);
}
