package com.acme.finance.leasing.lease.leasepreference;

/** Where a rolling lease preference is in its life cycle. */
public enum RollingLeasePreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingLeasePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
