package com.acme.finance.credit.exposure.budget;

import java.util.List;

/** A rule a pending exposure budget must pass. Check returns its problems, or none. */
public interface PendingExposureBudgetRule {
    List<String> check(PendingExposureBudget item);
}
