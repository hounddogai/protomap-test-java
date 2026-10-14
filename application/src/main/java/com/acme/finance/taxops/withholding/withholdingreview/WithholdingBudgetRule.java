package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.List;

/** A rule a withholding budget must pass. Check returns its problems, or none. */
public interface WithholdingBudgetRule {
    List<String> check(WithholdingBudget item);
}
