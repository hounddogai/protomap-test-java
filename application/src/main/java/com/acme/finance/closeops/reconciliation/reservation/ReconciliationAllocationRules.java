package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationAllocationRules {
    private ReconciliationAllocationRules() {}

    public static ReconciliationAllocationValidator defaultReconciliationAllocationValidator() {
        return new ReconciliationAllocationValidator(
                new ArrayList<>(List.of(
                        new ReconciliationAllocationAllowedNameRule(new ArrayList<>(List.of("strict", "seasonal"))),
                        new ReconciliationAllocationCodeLengthRule(16),
                        new ReconciliationAllocationAttemptsRangeRule(32, 64))));
    }
}
