package com.acme.finance.leasing.lease.slot;

/** Where a lenient lease slot is in its life cycle. */
public enum LenientLeaseSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientLeaseSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
