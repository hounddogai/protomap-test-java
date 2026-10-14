package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;

/** A rule a seasonal amortization budget must pass. Check returns its problems, or none. */
public interface SeasonalAmortizationBudgetRule {
    List<String> check(SeasonalAmortizationBudget item);
}
