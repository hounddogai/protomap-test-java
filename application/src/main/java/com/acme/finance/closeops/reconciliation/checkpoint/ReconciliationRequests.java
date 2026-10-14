package com.acme.finance.closeops.reconciliation.checkpoint;

public final class ReconciliationRequests {
    private ReconciliationRequests() {}

    /** Starts a reconciliation request in status new. */
    public static ReconciliationRequest newReconciliationRequest(String code, String name) {
        return new ReconciliationRequest(code, name, "", 0, false, "", "", ReconciliationRequestStatus.NEW);
    }
}
