package com.acme.finance.credit.creditline.target;

/** Where a rolling credit line batch is in its life cycle. */
public enum RollingCreditLineBatchStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingCreditLineBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
