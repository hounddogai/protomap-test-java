package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationLedgerRules {
    private ReconciliationLedgerRules() {}

    public static ReconciliationLedgerValidator defaultReconciliationLedgerValidator() {
        return new ReconciliationLedgerValidator(
                new ArrayList<>(List.of(
                        new ReconciliationLedgerCodePrefixRule("OPS"),
                        new ReconciliationLedgerRequiredNameRule("reconciliation ledger needs this field"),
                        new ReconciliationLedgerMinimumRangeRule(5.5, 3415.9),
                        new ReconciliationLedgerNameLengthRule(255))));
    }
}
