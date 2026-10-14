package com.acme.finance.investor.capitalcall.budget;

import java.util.List;

/** A rule a capital call budget must pass. Check returns its problems, or none. */
public interface CapitalCallBudgetRule {
    List<String> check(CapitalCallBudget item);
}
