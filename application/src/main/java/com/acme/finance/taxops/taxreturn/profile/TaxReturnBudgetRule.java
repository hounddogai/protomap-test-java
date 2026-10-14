package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;

/** A rule a tax return budget must pass. Check returns its problems, or none. */
public interface TaxReturnBudgetRule {
    List<String> check(TaxReturnBudget item);
}
