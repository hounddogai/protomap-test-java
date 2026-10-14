package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPoolBudgetRules {
    private PrimaryPoolBudgetRules() {}

    public static PrimaryPoolBudgetValidator defaultPrimaryPoolBudgetValidator() {
        return new PrimaryPoolBudgetValidator(
                new ArrayList<>(List.of(
                        new PrimaryPoolBudgetSummaryLengthRule(64),
                        new PrimaryPoolBudgetCodeLengthRule(80),
                        new PrimaryPoolBudgetArchivedGuardRule(2.1),
                        new PrimaryPoolBudgetRequiredCodeRule("primary pool budget needs an entry"))));
    }
}
