package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.List;

/** A rule a policy breach budget must pass. Check returns its problems, or none. */
public interface PolicyBreachBudgetRule {
    List<String> check(PolicyBreachBudget item);
}
