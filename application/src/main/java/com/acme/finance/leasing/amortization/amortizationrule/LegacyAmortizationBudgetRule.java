package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.List;

/** A rule a legacy amortization budget must pass. Check returns its problems, or none. */
public interface LegacyAmortizationBudgetRule {
    List<String> check(LegacyAmortizationBudget item);
}
