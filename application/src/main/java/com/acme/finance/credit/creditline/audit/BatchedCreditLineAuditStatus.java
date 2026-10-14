package com.acme.finance.credit.creditline.audit;

/** Where a batched credit line audit is in its life cycle. */
public enum BatchedCreditLineAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedCreditLineAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
