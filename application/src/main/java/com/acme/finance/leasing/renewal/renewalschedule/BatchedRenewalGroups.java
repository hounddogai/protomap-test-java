package com.acme.finance.leasing.renewal.renewalschedule;

public final class BatchedRenewalGroups {
    private BatchedRenewalGroups() {}

    /** Starts a batched renewal group in status open. */
    public static BatchedRenewalGroup newBatchedRenewalGroup(String code, String name) {
        return new BatchedRenewalGroup(code, name, 0.0, "", "", 0.0, BatchedRenewalGroupStatus.OPEN);
    }
}
