package com.acme.finance.credit.creditline.budget;

/** Where a credit line agreement is in its life cycle. */
public enum CreditLineAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CreditLineAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
