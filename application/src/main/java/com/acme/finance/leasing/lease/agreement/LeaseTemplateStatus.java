package com.acme.finance.leasing.lease.agreement;

/** Where a lease template is in its life cycle. */
public enum LeaseTemplateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LeaseTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
