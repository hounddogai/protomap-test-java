package com.acme.finance.credit.creditline.notice;

/** Where a credit line notice is in its life cycle. */
public enum CreditLineNoticeStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CreditLineNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
