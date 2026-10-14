package com.acme.finance.fpna.allocation.policy;

/** Where a strict allocation notice is in its life cycle. */
public enum StrictAllocationNoticeStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictAllocationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
