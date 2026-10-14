package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationCycleRules {
    private ReconciliationCycleRules() {}

    public static ReconciliationCycleValidator defaultReconciliationCycleValidator() {
        return new ReconciliationCycleValidator(
                new ArrayList<>(List.of(
                        new ReconciliationCycleInvoiceRefLengthRule(16),
                        new ReconciliationCycleRequiredInvoiceRefRule("reconciliation cycle needs an entry"),
                        new ReconciliationCycleTitleLengthRule(120),
                        new ReconciliationCycleRequiredTitleRule("reconciliation cycle needs a value"),
                        new ReconciliationCycleAllowedInvoiceRefRule(new ArrayList<>(List.of("default"))),
                        new ReconciliationCycleRequiredContactEmailRule("reconciliation cycle needs an entry"))));
    }
}
