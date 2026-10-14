package com.acme.finance.leasing.amortization.group;

import java.util.List;

/** A rule a amortization budget must pass. Check returns its problems, or none. */
public interface AmortizationBudgetRule {
    List<String> check(AmortizationBudget item);
}
