package com.acme.finance.revrec.contract.review;

/** Where a default contract request is in its life cycle. */
public enum DefaultContractRequestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultContractRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
