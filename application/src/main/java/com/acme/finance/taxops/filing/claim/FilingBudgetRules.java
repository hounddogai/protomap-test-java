package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public final class FilingBudgetRules {
    private FilingBudgetRules() {}

    public static FilingBudgetValidator defaultFilingBudgetValidator() {
        return new FilingBudgetValidator(
                new ArrayList<>(List.of(
                        new FilingBudgetRequiredLabelRule("filing budget needs this field"),
                        new FilingBudgetLabelLengthRule(3600),
                        new FilingBudgetAllowedCodeRule(new ArrayList<>(List.of("tiered"))),
                        new FilingBudgetBookingDateRangeRule(16, 32),
                        new FilingBudgetTaxRateRangeRule(2.8, 3020.1),
                        new FilingBudgetCodePrefixRule("ACM"))));
    }
}
