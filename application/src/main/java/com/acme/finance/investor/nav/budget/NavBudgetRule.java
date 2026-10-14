package com.acme.finance.investor.nav.budget;

import java.util.List;

/** A rule a nav budget must pass. Check returns its problems, or none. */
public interface NavBudgetRule {
    List<String> check(NavBudget item);
}
