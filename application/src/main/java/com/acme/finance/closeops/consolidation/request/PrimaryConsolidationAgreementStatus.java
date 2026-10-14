package com.acme.finance.closeops.consolidation.request;

/** Where a primary consolidation agreement is in its life cycle. */
public enum PrimaryConsolidationAgreementStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryConsolidationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
