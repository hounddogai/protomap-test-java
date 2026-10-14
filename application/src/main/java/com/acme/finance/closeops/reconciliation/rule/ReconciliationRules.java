package com.acme.finance.closeops.reconciliation.rule;

public final class ReconciliationRules {
    private ReconciliationRules() {}

    /** Starts a reconciliation rule in status requested. */
    public static ReconciliationRule newReconciliationRule(String code, String label) {
        return new ReconciliationRule(
                code,
                label,
                0,
                "",
                "",
                0,
                0.0,
                0.0,
                false,
                0.0,
                ReconciliationRuleStatus.REQUESTED);
    }
}
