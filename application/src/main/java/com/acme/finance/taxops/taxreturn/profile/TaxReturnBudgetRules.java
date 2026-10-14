package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnBudgetRules {
    private TaxReturnBudgetRules() {}

    public static TaxReturnBudgetValidator defaultTaxReturnBudgetValidator() {
        return new TaxReturnBudgetValidator(
                new ArrayList<>(List.of(
                        new TaxReturnBudgetVisibleGuardRule(86400),
                        new TaxReturnBudgetRequiredCodeRule("tax return budget needs an entry"),
                        new TaxReturnBudgetRequiredEntityCodeRule("tax return budget needs an entry"),
                        new TaxReturnBudgetTitleLengthRule(64),
                        new TaxReturnBudgetScoreRangeRule(6.6, 1242.5))));
    }
}
