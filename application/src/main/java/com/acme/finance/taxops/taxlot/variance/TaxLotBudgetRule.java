package com.acme.finance.taxops.taxlot.variance;

import java.util.List;

/** A rule a tax lot budget must pass. Check returns its problems, or none. */
public interface TaxLotBudgetRule {
    List<String> check(TaxLotBudget item);
}
