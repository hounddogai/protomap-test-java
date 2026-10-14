package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public final class FilingBudgetRules {
    private FilingBudgetRules() {}

    public static FilingBudgetValidator defaultFilingBudgetValidator() {
        return new FilingBudgetValidator(
                new ArrayList<>(List.of(
                        new FilingBudgetRequiredTitleRule("filing budget needs a value"),
                        new FilingBudgetRequiredCodeRule("filing budget needs an entry"),
                        new FilingBudgetThresholdRangeRule(0.8, 1354.2),
                        new FilingBudgetAllowedTitleRule(new ArrayList<>(List.of("rolling", "tiered", "regional"))),
                        new FilingBudgetRequiredTimezoneRule("filing budget needs this field"),
                        new FilingBudgetCodeLengthRule(16))));
    }
}
