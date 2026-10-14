package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationDraftRules {
    private ReconciliationDraftRules() {}

    public static ReconciliationDraftValidator defaultReconciliationDraftValidator() {
        return new ReconciliationDraftValidator(
                new ArrayList<>(List.of(
                        new ReconciliationDraftAllowedLabelRule(new ArrayList<>()),
                        new ReconciliationDraftCodePrefixRule("REF"),
                        new ReconciliationDraftLabelLengthRule(255))));
    }
}
