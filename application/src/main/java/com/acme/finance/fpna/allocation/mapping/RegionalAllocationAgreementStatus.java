package com.acme.finance.fpna.allocation.mapping;

/** Where a regional allocation agreement is in its life cycle. */
public enum RegionalAllocationAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalAllocationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
