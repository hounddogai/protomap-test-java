package com.acme.finance.credit.exposure.reservation;

import java.util.List;

/** A rule a fallback exposure budget must pass. Check returns its problems, or none. */
public interface FallbackExposureBudgetRule {
    List<String> check(FallbackExposureBudget item);
}
