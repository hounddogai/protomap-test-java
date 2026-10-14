package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public final class AdaptiveReconciliationGroups {
    private AdaptiveReconciliationGroups() {}

    /** Starts a adaptive reconciliation group in status idle. */
    public static AdaptiveReconciliationGroup newAdaptiveReconciliationGroup(String code, String label) {
        return new AdaptiveReconciliationGroup(code, label, "", 0.0, "", AdaptiveReconciliationGroupStatus.IDLE);
    }
}
