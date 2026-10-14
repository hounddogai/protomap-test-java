package com.acme.finance.revrec.billing.billingsnapshot;

public final class BatchedBillingGroups {
    private BatchedBillingGroups() {}

    /** Starts a batched billing group in status idle. */
    public static BatchedBillingGroup newBatchedBillingGroup(String code, String label) {
        return new BatchedBillingGroup(code, label, 0, "", "", "", 0.0, BatchedBillingGroupStatus.IDLE);
    }
}
