package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationSummaryRules {
    private ReconciliationSummaryRules() {}

    public static ReconciliationSummaryValidator defaultReconciliationSummaryValidator() {
        return new ReconciliationSummaryValidator(
                new ArrayList<>(List.of(
                        new ReconciliationSummaryRequiredLedgerCodeRule("reconciliation summary needs a value"),
                        new ReconciliationSummaryGraceDaysRangeRule(32, 80),
                        new ReconciliationSummaryCodeLengthRule(80),
                        new ReconciliationSummaryBudgetRangeRule(1.1, 1899.2),
                        new ReconciliationSummaryNameLengthRule(32),
                        new ReconciliationSummaryAllowedCounterpartyRule(new ArrayList<>()))));
    }
}
