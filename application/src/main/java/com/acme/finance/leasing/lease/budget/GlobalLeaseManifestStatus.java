package com.acme.finance.leasing.lease.budget;

/** Where a global lease manifest is in its life cycle. */
public enum GlobalLeaseManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalLeaseManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
