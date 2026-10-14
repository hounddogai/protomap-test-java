package com.acme.finance.credit.exposure.segment;

import java.util.List;

/** A rule a default exposure budget must pass. Check returns its problems, or none. */
public interface DefaultExposureBudgetRule {
    List<String> check(DefaultExposureBudget item);
}
