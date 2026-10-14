package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public final class BillingBudgetRules {
    private BillingBudgetRules() {}

    public static BillingBudgetValidator defaultBillingBudgetValidator() {
        return new BillingBudgetValidator(
                new ArrayList<>(List.of(
                        new BillingBudgetRequiredTitleRule("billing budget needs this field"),
                        new BillingBudgetRequiredCodeRule("billing budget needs an entry"),
                        new BillingBudgetAllowedCodeRule(new ArrayList<>(List.of("rolling", "lenient", "lenient"))),
                        new BillingBudgetCodeLengthRule(32))));
    }
}
