package com.acme.finance.investor.fund.budget;

import java.util.List;

/** A rule a fund budget must pass. Check returns its problems, or none. */
public interface FundBudgetRule {
    List<String> check(FundBudget item);
}
