package com.acme.finance.closeops.reconciliation.reconciliationgroup;

public final class LenientReconciliationRules {
    private LenientReconciliationRules() {}

    /** Starts a lenient reconciliation rule in status created. */
    public static LenientReconciliationRule newLenientReconciliationRule(String code, String title) {
        return new LenientReconciliationRule(
                code,
                title,
                "",
                0.0,
                0.0,
                0,
                0,
                0,
                LenientReconciliationRuleStatus.CREATED);
    }
}
