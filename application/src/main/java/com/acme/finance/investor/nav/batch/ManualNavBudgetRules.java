package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public final class ManualNavBudgetRules {
    private ManualNavBudgetRules() {}

    public static ManualNavBudgetValidator defaultManualNavBudgetValidator() {
        return new ManualNavBudgetValidator(
                new ArrayList<>(List.of(
                        new ManualNavBudgetAllowedCodeRule(new ArrayList<>(List.of("primary"))),
                        new ManualNavBudgetNameLengthRule(1000),
                        new ManualNavBudgetRequiredNameRule("manual nav budget needs this field"),
                        new ManualNavBudgetCodeLengthRule(80),
                        new ManualNavBudgetRequiredCodeRule("manual nav budget needs a value"),
                        new ManualNavBudgetCodePrefixRule("ACM"))));
    }
}
