package com.acme.finance.credit.creditline.linegroup;

import java.util.List;

/** A rule a credit line budget must pass. Check returns its problems, or none. */
public interface CreditLineBudgetRule {
    List<String> check(CreditLineBudget item);
}
