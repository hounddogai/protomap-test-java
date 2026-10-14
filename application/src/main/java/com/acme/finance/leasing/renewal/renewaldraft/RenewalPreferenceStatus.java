package com.acme.finance.leasing.renewal.renewaldraft;

/** Where a renewal preference is in its life cycle. */
public enum RenewalPreferenceStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RenewalPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
