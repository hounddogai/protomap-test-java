package com.acme.finance.credit.covenant.recorditem;

import java.util.List;

/** A rule a covenant budget must pass. Check returns its problems, or none. */
public interface CovenantBudgetRule {
    List<String> check(CovenantBudget item);
}
