package com.acme.finance.credit.exposure.allocation;

import java.util.List;

/** A rule a exposure budget must pass. Check returns its problems, or none. */
public interface ExposureBudgetRule {
    List<String> check(ExposureBudget item);
}
