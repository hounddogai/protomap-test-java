package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.List;

/** A rule a limit breach budget must pass. Check returns its problems, or none. */
public interface LimitBreachBudgetRule {
    List<String> check(LimitBreachBudget item);
}
