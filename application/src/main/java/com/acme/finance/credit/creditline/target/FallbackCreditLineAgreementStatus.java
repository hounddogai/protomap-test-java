package com.acme.finance.credit.creditline.target;

/** Where a fallback credit line agreement is in its life cycle. */
public enum FallbackCreditLineAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackCreditLineAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
