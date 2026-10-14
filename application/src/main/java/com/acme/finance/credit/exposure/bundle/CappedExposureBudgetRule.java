package com.acme.finance.credit.exposure.bundle;

import java.util.List;

/** A rule a capped exposure budget must pass. Check returns its problems, or none. */
public interface CappedExposureBudgetRule {
    List<String> check(CappedExposureBudget item);
}
