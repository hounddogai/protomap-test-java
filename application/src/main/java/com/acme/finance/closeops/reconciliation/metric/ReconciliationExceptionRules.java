package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationExceptionRules {
    private ReconciliationExceptionRules() {}

    public static ReconciliationExceptionValidator defaultReconciliationExceptionValidator() {
        return new ReconciliationExceptionValidator(
                new ArrayList<>(List.of(
                        new ReconciliationExceptionRequiredCodeRule("reconciliation exception needs an entry"),
                        new ReconciliationExceptionCodeLengthRule(64),
                        new ReconciliationExceptionRequiredNotesRule("reconciliation exception needs a value"),
                        new ReconciliationExceptionChecksumLengthRule(16))));
    }
}
