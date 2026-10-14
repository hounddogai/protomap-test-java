package com.acme.finance.regreport.filing.audit;

/** Where a filing bundle is in its life cycle. */
public enum FilingBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FilingBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
