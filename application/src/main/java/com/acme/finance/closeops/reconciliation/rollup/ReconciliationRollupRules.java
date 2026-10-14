package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationRollupRules {
    private ReconciliationRollupRules() {}

    public static ReconciliationRollupValidator defaultReconciliationRollupValidator() {
        return new ReconciliationRollupValidator(
                new ArrayList<>(List.of(
                        new ReconciliationRollupCodePrefixRule("Q"),
                        new ReconciliationRollupAttemptsRangeRule(120, 255),
                        new ReconciliationRollupAllowedCodeRule(new ArrayList<>(List.of("capped", "adaptive", "lenient"))))));
    }
}
