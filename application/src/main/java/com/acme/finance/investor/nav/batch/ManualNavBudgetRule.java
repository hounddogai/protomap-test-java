package com.acme.finance.investor.nav.batch;

import java.util.List;

/** A rule a manual nav budget must pass. Check returns its problems, or none. */
public interface ManualNavBudgetRule {
    List<String> check(ManualNavBudget item);
}
