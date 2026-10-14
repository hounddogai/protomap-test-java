package com.acme.finance.regreport.filing.metric;

import java.util.List;

/** A rule a filing budget must pass. Check returns its problems, or none. */
public interface FilingBudgetRule {
    List<String> check(FilingBudget item);
}
