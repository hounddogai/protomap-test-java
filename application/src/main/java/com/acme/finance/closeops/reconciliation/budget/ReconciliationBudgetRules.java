package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationBudgetRules {
    private ReconciliationBudgetRules() {}

    public static ReconciliationBudgetValidator defaultReconciliationBudgetValidator() {
        return new ReconciliationBudgetValidator(
                new ArrayList<>(List.of(
                        new ReconciliationBudgetRevisionRangeRule(80, 3600),
                        new ReconciliationBudgetRequiredTitleRule("reconciliation budget needs a value"),
                        new ReconciliationBudgetCodePrefixRule("REF"),
                        new ReconciliationBudgetOwnerIdLengthRule(120),
                        new ReconciliationBudgetRequiredCodeRule("reconciliation budget needs an entry"),
                        new ReconciliationBudgetArchivedGuardRule(64))));
    }
}
