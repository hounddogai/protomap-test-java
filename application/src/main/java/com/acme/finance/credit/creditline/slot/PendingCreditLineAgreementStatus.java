package com.acme.finance.credit.creditline.slot;

/** Where a pending credit line agreement is in its life cycle. */
public enum PendingCreditLineAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingCreditLineAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
