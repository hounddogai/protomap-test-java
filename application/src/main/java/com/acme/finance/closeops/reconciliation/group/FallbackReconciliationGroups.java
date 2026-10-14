package com.acme.finance.closeops.reconciliation.group;

public final class FallbackReconciliationGroups {
    private FallbackReconciliationGroups() {}

    /** Starts a fallback reconciliation group in status created. */
    public static FallbackReconciliationGroup newFallbackReconciliationGroup(String code, String name) {
        return new FallbackReconciliationGroup(code, name, "", 0, 0.0, "", FallbackReconciliationGroupStatus.CREATED);
    }
}
