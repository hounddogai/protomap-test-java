package com.acme.finance.leasing.lease.manifest;

public final class BatchedLeasePolicies {
    private BatchedLeasePolicies() {}

    /** Starts a batched lease policy in status idle. */
    public static BatchedLeasePolicy newBatchedLeasePolicy(String code, String label) {
        return new BatchedLeasePolicy(code, label, 0, 0, "", 0, "", BatchedLeasePolicyStatus.IDLE);
    }
}
