package com.acme.finance.investor.allocation.allocationwindow;

public final class BatchedAllocationAgreements {
    private BatchedAllocationAgreements() {}

    /** Starts a batched allocation agreement in status created. */
    public static BatchedAllocationAgreement newBatchedAllocationAgreement(String code, String label) {
        return new BatchedAllocationAgreement(code, label, 0, 0, 0, "", BatchedAllocationAgreementStatus.CREATED);
    }
}
