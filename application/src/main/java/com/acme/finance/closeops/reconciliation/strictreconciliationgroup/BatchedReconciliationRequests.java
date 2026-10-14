package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public final class BatchedReconciliationRequests {
    private BatchedReconciliationRequests() {}

    /** Starts a batched reconciliation request in status planned. */
    public static BatchedReconciliationRequest newBatchedReconciliationRequest(String code, String name) {
        return new BatchedReconciliationRequest(
                code,
                name,
                "",
                0.0,
                "",
                "",
                "",
                BatchedReconciliationRequestStatus.PLANNED);
    }
}
