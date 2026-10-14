package com.acme.finance.investor.capitalcall.variance;

import java.util.List;

/** A rule a adaptive capital call budget must pass. Check returns its problems, or none. */
public interface AdaptiveCapitalCallBudgetRule {
    List<String> check(AdaptiveCapitalCallBudget item);
}
