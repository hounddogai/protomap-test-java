package com.acme.finance.taxops.taxlot.bundle;

import java.util.List;

/** A rule a fallback tax lot budget must pass. Check returns its problems, or none. */
public interface FallbackTaxLotBudgetRule {
    List<String> check(FallbackTaxLotBudget item);
}
