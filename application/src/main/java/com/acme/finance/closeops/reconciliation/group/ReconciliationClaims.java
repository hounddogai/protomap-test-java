package com.acme.finance.closeops.reconciliation.group;

public final class ReconciliationClaims {
    private ReconciliationClaims() {}

    /** Starts a reconciliation claim in status requested. */
    public static ReconciliationClaim newReconciliationClaim(String code, String label) {
        return new ReconciliationClaim(code, label, 0, "", "", ReconciliationClaimStatus.REQUESTED);
    }
}
