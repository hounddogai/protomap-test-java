package com.acme.finance.leasing.renewal.renewalschedule;

/** Where a renewal draft is in its life cycle. */
public enum RenewalDraftStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RenewalDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
