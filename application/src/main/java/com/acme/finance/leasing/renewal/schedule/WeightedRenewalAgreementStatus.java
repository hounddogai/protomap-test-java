package com.acme.finance.leasing.renewal.schedule;

/** Where a weighted renewal agreement is in its life cycle. */
public enum WeightedRenewalAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedRenewalAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
