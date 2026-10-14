package com.acme.finance.credit.creditline.budget;

import java.util.List;

/** A rule a default credit line budget must pass. Check returns its problems, or none. */
public interface DefaultCreditLineBudgetRule {
    List<String> check(DefaultCreditLineBudget item);
}
