package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.HashMap;

public final class BatchedPolicyBreachRecords {
    private BatchedPolicyBreachRecords() {}

    /** Starts a batched policy breach record in status open. */
    public static BatchedPolicyBreachRecord newBatchedPolicyBreachRecord(String code, String title) {
        return new BatchedPolicyBreachRecord(
                code,
                title,
                0.0,
                "",
                "",
                0,
                new HashMap<>(),
                "",
                "",
                BatchedPolicyBreachRecordStatus.OPEN);
    }
}
