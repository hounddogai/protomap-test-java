package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;

public final class ReconciliationPolicies {
    private ReconciliationPolicies() {}

    /** Starts a reconciliation policy in status new. */
    public static ReconciliationPolicy newReconciliationPolicy(String code, String name) {
        return new ReconciliationPolicy(
                code,
                name,
                0.0,
                0.0,
                0.0,
                "",
                "",
                new ArrayList<>(),
                0.0,
                "",
                "",
                ReconciliationPolicyStatus.NEW);
    }
}
