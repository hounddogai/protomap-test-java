package com.acme.finance.regreport.filing.snapshot;

public final class BatchedFilingAudits {
    private BatchedFilingAudits() {}

    /** Starts a batched filing audit in status created. */
    public static BatchedFilingAudit newBatchedFilingAudit(String code, String name) {
        return new BatchedFilingAudit(code, name, "", "", "", "", 0, 0, "", 0, false, BatchedFilingAuditStatus.CREATED);
    }
}
