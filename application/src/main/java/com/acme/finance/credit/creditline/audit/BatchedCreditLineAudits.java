package com.acme.finance.credit.creditline.audit;

public final class BatchedCreditLineAudits {
    private BatchedCreditLineAudits() {}

    /** Starts a batched credit line audit in status draft. */
    public static BatchedCreditLineAudit newBatchedCreditLineAudit(String code, String label) {
        return new BatchedCreditLineAudit(code, label, 0.0, 0.0, "", "", 0, BatchedCreditLineAuditStatus.DRAFT);
    }
}
